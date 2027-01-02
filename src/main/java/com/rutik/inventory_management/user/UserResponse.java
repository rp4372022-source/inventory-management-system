package com.rutik.inventory_management.user;

import lombok.Builder;

import java.time.LocalDateTime;

public record UserResponse(
        Long userId,
        String name,
        String email,
        Role role,
        LocalDateTime createdAt
) {
    @Builder
    public UserResponse{}
}
