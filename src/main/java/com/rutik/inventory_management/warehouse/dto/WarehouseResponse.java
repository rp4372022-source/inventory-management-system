package com.rutik.inventory_management.warehouse.dto;

public record WarehouseResponse(
        Long id,
        String name,
        String code,
        Long categoryId,
        String categoryName
) { }
