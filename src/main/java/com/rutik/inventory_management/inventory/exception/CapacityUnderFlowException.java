package com.rutik.inventory_management.inventory.exception;

public class CapacityUnderFlowException extends RuntimeException {
    public CapacityUnderFlowException(String message) {
        super(message);
    }
}
