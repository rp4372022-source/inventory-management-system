package com.rutik.inventory_management.user;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record AddUserRequest(
        @NotBlank(message = "Email cannot be blank")
        @Email(message = "Please enter valid email")
        String email,
        @NotBlank(message = "Name cannot be blank")
        String name,
        @NotBlank(message = "Password cannot be blank")
        String password,
        @NotBlank(message = "Role cannot be blank")
        Role role
) {
}
