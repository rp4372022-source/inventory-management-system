package com.rutik.inventory_management.warehouse.exception;

import com.rutik.inventory_management.exception.DuplicateResourceException;

public class ShelfAlreadyExistsException extends DuplicateResourceException {
    public ShelfAlreadyExistsException(String message) {
        super(message);
    }
}
