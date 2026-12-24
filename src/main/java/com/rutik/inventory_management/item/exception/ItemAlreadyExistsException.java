package com.rutik.inventory_management.item.exception;

import com.rutik.inventory_management.exception.DuplicateResourceException;

public class ItemAlreadyExistsException extends DuplicateResourceException {
    public ItemAlreadyExistsException(String message) {
        super(message);
    }
}
