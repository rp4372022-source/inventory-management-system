package com.rutik.inventory_management.user;

import lombok.Builder;

public record UserResponse(
        Long userId,
        String name,
        String token
) {
    @Builder
    public UserResponse{}
}
