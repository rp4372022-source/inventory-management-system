package com.rutik.inventory_management.warehouse.exception;

public class WarehouseAlreadyExistException extends RuntimeException {
    public WarehouseAlreadyExistException(String message) {
        super(message);
    }
}
