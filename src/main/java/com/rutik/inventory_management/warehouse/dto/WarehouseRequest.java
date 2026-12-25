package com.rutik.inventory_management.warehouse.dto;

import jakarta.validation.constraints.NotBlank;

public record WarehouseRequest(
        @NotBlank(message = "name cannot be blank")
        String name,
        @NotBlank(message = "code cannot be blank")
        String code
) {
        public WarehouseRequest{
                name = (name == null) ? null : name.strip().replaceAll("\\s+","-");
                code = (code == null) ? null : code.strip().replaceAll("\\s+","-");
        }
}
