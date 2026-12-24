package com.rutik.inventory_management.supplier;

import com.rutik.inventory_management.exception.ResourceNotFoundException;

public class SupplierNotFoundException extends ResourceNotFoundException {
    public SupplierNotFoundException(String message) {
        super(message);
    }
}
