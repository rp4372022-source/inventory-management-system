package com.rutik.inventory_management.inventory.exception;

public class StockExistsException extends InventoryException {
    public StockExistsException(String message) {
        super(message);
    }
}
