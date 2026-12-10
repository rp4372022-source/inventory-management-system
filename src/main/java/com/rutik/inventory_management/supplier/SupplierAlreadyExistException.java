package com.rutik.inventory_management.supplier;

public class SupplierAlreadyExistException extends RuntimeException {
    public SupplierAlreadyExistException(String message) {
        super(message);
    }
}
