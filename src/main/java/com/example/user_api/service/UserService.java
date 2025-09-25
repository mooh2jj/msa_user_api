package com.example.user_api.service;

import com.example.user_api.client.PointClient;
import com.example.user_api.domain.entity.User;
import com.example.user_api.dto.UserResponse;
import com.example.user_api.dto.UserSignUpRequest;
import com.example.user_api.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.LongStream;

@Slf4j
@Service
@Transactional
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    private final PointClient pointClient;


    @Transactional(readOnly = true)
    public List<UserResponse> getUsers() {
        return userRepository.findAll().stream()
                .map(UserResponse::of)
                .toList();
    }

    @Transactional(readOnly = true)
    public UserResponse getUserById(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("not found, userId: " + userId));

        return UserResponse.of(user);

    }

    public void signUp(UserSignUpRequest request) {
        log.info("signUp: {}", request);

        User savedUser = userRepository.save(User.ofSignUp(request));
        // 회원가입하면 포인트 1000점 적립
        pointClient.addPoint(savedUser.getId(), 1000);
    }


    public void initData() {
        log.info("Initializing user data...");
        LongStream.rangeClosed(1, 10).forEach(i -> {
            User user = User.builder()
                    .name("user" + i)
                    .email("user" + i + "@example.com")
                    .password("password" + i)
                    .build();
            userRepository.save(user);
        });
    }



}
