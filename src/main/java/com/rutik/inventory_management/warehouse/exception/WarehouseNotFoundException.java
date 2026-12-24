package com.rutik.inventory_management.warehouse.exception;

import com.rutik.inventory_management.exception.ResourceNotFoundException;

public class WarehouseNotFoundException extends ResourceNotFoundException {
    public WarehouseNotFoundException(String message) {
        super(message);
    }
}
