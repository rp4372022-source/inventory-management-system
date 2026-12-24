package com.rutik.inventory_management.inventory.exception;

import com.rutik.inventory_management.exception.DuplicateResourceException;

public class InventoryAlreadyExistsException extends DuplicateResourceException {
    public InventoryAlreadyExistsException(String message) {
        super(message);
    }
}
