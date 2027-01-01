package com.rutik.inventory_management.user;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record UserRequest(
        @NotBlank(message = "Email required")
        @Email(message = "Please enter valid email address")
        String email,
        @NotBlank(message = "Password required")
        String password
) { }
