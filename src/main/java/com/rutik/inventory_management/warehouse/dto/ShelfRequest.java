package com.rutik.inventory_management.warehouse.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record ShelfRequest (
        @NotNull(message = "name cannot be null")
        @NotBlank
        String name,
        @NotNull(message = "capacity cannot be null")
        @Positive(message = "capacity cannot be negative or zero")
        int capacity
)
{ }
