package com.rutik.inventory_management.shelf.dto;

public record ShelfResponse (
        int id,
        String name,
        int maxCapacity
)
{ }
