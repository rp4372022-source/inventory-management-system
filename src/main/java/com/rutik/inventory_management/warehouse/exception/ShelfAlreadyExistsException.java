package com.rutik.inventory_management.warehouse.exception;

public class ShelfAlreadyExistsException extends RuntimeException {
    public ShelfAlreadyExistsException(String message) {
        super(message);
    }
}
