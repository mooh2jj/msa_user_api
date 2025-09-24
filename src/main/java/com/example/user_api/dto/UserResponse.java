package com.example.user_api.dto;

import com.example.user_api.domain.entity.User;
import lombok.Builder;
import lombok.Getter;
import lombok.ToString;

@Getter
@Builder
@ToString
public class UserResponse {

    private final Long userId;
    private final String name;
    private final String email;

    public static UserResponse of(User user) {
        return UserResponse.builder()
                .userId(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .build();
    }
}
