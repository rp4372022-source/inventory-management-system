package com.rutik.inventory_management.supplier;

import com.rutik.inventory_management.exception.DuplicateResourceException;

public class SupplierAlreadyExistException extends DuplicateResourceException {
    public SupplierAlreadyExistException(String message) {
        super(message);
    }
}
