package com.rutik.inventory_management.inventory.exception;

import com.rutik.inventory_management.exception.ResourceNotFoundException;

public class InventoryNotFoundException extends ResourceNotFoundException {
    public InventoryNotFoundException(String msg){
        super(msg);
    }
}
