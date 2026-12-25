package com.rutik.inventory_management.warehouse.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record ShelfRequest (
        @NotNull(message = "warehouse id required")
        @Positive(message = "warehouse id must be positive")
        Long warehouseId,

        @NotBlank(message = "name cannot be blank")
        String name,

        @Positive(message = "capacity must be positive")
        int capacity
)
{
        public ShelfRequest{
                name = (name == null) ? null : name.strip().replaceAll("\\s+","-"); // \\s+ means all white space
        }
}
