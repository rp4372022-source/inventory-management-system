package com.rutik.inventory_management.inventory.exception;

public class CapacityExceededException extends InventoryException{
    public CapacityExceededException(String message) {
        super(message);
    }
}
