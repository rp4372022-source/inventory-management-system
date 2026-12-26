package com.rutik.inventory_management.inventory.exception;

public class CapacityUnderFlowException extends InventoryException {
    public CapacityUnderFlowException(String message) {
        super(message);
    }
}
