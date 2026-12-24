package com.rutik.inventory_management.warehouse.exception;

import com.rutik.inventory_management.exception.ResourceNotFoundException;

public class ShelfNotFoundException extends ResourceNotFoundException {
    public ShelfNotFoundException(String m){
        super(m);
    }
}
