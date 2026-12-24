package com.rutik.inventory_management.audit;

import com.rutik.inventory_management.exception.ResourceNotFoundException;

public class AuditNotFoundException extends ResourceNotFoundException {
    public AuditNotFoundException(String message) {
        super(message);
    }
}
