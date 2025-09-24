package com.example.user_api.controller;

import com.example.user_api.dto.UserResponse;
import com.example.user_api.dto.UserSignUpRequest;
import com.example.user_api.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {


    private final UserService userService;

    @GetMapping
    public ResponseEntity<?> getUsers() {
        List<UserResponse> responseList = userService.getUsers();

        return ResponseEntity.ok(responseList);
    }

    @GetMapping("/{userId}")
    public ResponseEntity<UserResponse> getUser(@PathVariable Long userId) {
        UserResponse response = userService.getUserById(userId);
        return ResponseEntity.ok(response);
    }

    // 회원가입
    @PostMapping("/sign-up")
    public ResponseEntity<?> signUp(@RequestBody UserSignUpRequest request) {

        userService.signUp(request);

        return ResponseEntity.ok("회원가입 되었습니다!");
    }
}
