package com.rutik.inventory_management.warehouse.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

public record ShelfRequest (
        @NotNull(message = "warehouse id cannot be null")
        @PositiveOrZero(message = "warehouse id cannot be negative")
        Long warehouseId,
        @NotNull(message = "name cannot be null")
        @NotBlank(message = "name cannot be blank")
        String name,
        @NotNull(message = "capacity cannot be null")
        @Positive(message = "capacity cannot be negative or zero")
        int capacity
)
{ }
