package com.example.user_api.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class UserSignUpRequest {
    private String name;
    private String email;
    private String password;
}
