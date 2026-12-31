package com.rutik.inventory_management.subcategory;

import com.rutik.inventory_management.exception.ResourceNotFoundException;

public class SubCategoryNotFoundException extends ResourceNotFoundException {
    public SubCategoryNotFoundException(String message) {
        super(message);
    }
}
