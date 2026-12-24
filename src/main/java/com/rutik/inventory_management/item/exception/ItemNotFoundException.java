package com.rutik.inventory_management.item.exception;


import com.rutik.inventory_management.exception.ResourceNotFoundException;

public class ItemNotFoundException extends ResourceNotFoundException {
    public ItemNotFoundException(String msg){
        super(msg);
    }
}
