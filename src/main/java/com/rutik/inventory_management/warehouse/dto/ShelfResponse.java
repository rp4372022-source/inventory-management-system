package com.rutik.inventory_management.warehouse.dto;

public record ShelfResponse (
        int id,
        String name,
        int maxCapacity
)
{ }
