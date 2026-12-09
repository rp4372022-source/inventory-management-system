package com.rutik.inventory_management.warehouse.exception;

public class ShelfNotFoundException extends RuntimeException{
    public ShelfNotFoundException(String m){
        super(m);
    }
}
