package com.rutik.inventory_management.warehouse.exception;

import com.rutik.inventory_management.exception.DuplicateResourceException;

public class WarehouseAlreadyExistException extends DuplicateResourceException {
    public WarehouseAlreadyExistException(String message) {
        super(message);
    }
}
