package com.rutik.inventory_management.inventory.exception;

public class StockExistsException extends RuntimeException {
    public StockExistsException(String message) {
        super(message);
    }
}
