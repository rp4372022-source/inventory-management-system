package com.rutik.inventory_management.warehouse.dto;

public record ShelfResponse (
        Long id,
        Long warehouseId,
        String name,
        int maxCapacity
)
{ }
