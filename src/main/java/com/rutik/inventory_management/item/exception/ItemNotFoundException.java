package com.rutik.inventory_management.item.exception;

import com.rutik.inventory_management.item.ItemResponseDTO;

public class ItemNotFoundException extends RuntimeException {
    public ItemNotFoundException(String msg){
        super(msg);
    }
}
