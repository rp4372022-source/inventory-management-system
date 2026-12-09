package com.rutik.inventory_management.warehouse.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record AddWarehouseRequest(
        @NotNull(message = "name cannot be null")
        @NotBlank(message = "name cannot be blank")
        String name,
        @NotNull(message = "code cannot be null")
        @NotBlank(message = "code cannot be blank")
        String code
) {
}
