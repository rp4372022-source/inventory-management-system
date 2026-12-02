package com.rutik.inventory_management.item.exception;


public class ItemNotFoundException extends RuntimeException {
    public ItemNotFoundException(String msg){
        super(msg);
    }
}
