package com.rutik.inventory_management.security;

import lombok.Builder;

public record LoginResponse (
        Long userId,
        String name,
        String token
) {
    @Builder
    public LoginResponse{}
}
