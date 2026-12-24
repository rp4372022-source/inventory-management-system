package com.rutik.inventory_management.category;

import com.rutik.inventory_management.exception.DuplicateResourceException;

public class CategoryAlreadyExistsException extends DuplicateResourceException {
    public CategoryAlreadyExistsException(String message) {
        super(message);
    }
}
