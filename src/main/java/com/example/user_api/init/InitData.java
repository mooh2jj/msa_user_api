package com.example.user_api.init;

import com.example.user_api.repository.UserRepository;
import com.example.user_api.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Slf4j
@Configuration
//@Profile({"!prod"})
@RequiredArgsConstructor
public class InitData {

    private final UserService userService;

    @Bean
    public CommandLineRunner init(UserRepository userRepository) {
        return args -> {
            log.info("Initializing user data...");
            if (userRepository.count() > 0L) {
                return;
            }
            // user 데이터 초기화
            userService.initData();
            log.info("Product data initialization complete.");
        };
    }
}