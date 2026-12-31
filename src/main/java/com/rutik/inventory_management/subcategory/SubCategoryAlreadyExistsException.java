package com.rutik.inventory_management.subcategory;

import com.rutik.inventory_management.exception.DuplicateResourceException;

public class SubCategoryAlreadyExistsException extends DuplicateResourceException {
    public SubCategoryAlreadyExistsException(String message) {
        super(message);
    }
}
