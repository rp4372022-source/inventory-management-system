package com.rutik.inventory_management.user;

import jakarta.persistence.EnumeratedValue;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

public record UserRequest(
        @NotBlank(message = "Email cannot be blank")
        @Email(message = "Please enter valid email")
        String email,
        @NotBlank(message = "Name cannot be blank")
        String name,
        @NotBlank(message = "Password cannot be blank")
        String password,
        @NotNull(message = "Role cannot be blank")
        @EnumeratedValue
        Role role
) {
        @Builder
        public UserRequest{}
}
