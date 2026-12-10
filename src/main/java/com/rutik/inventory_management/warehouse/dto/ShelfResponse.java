package com.rutik.inventory_management.warehouse.dto;

public record ShelfResponse (
        int id,
        long warehouseId,
        String name,
        int maxCapacity
)
{ }
