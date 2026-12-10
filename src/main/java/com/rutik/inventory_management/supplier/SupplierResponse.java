package com.rutik.inventory_management.supplier;

public record SupplierResponse(
        Long id,
        String name,
        String address,
        String contactPerson,
        String contactNumber,
        String email
) { }
