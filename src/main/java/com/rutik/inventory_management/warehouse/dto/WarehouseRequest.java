package com.rutik.inventory_management.warehouse.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record WarehouseRequest(
        @NotBlank(message = "name cannot be blank")
        String name,

        @NotBlank(message = "code cannot be blank")
        String code,

        @NotNull(message = "category id must required")
        @Positive(message = "category id must be positive")
        Long categoryId
) {
        public WarehouseRequest{
                name = (name == null) ? null : name.strip().replaceAll("\\s+","-");
                code = (code == null) ? null : code.strip().replaceAll("\\s+","-");
        }
}
