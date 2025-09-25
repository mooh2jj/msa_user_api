package com.example.user_api.dto;

import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class AddPointRequest {

    private Long userId;
    private int amount;

    public static AddPointRequest of(Long userId, int amount) {
        return AddPointRequest.builder()
                .userId(userId)
                .amount(amount)
                .build();
    }
}
