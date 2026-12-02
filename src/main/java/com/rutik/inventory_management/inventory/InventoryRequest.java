package com.rutik.inventory_management.inventory;

//request DTO

import com.rutik.inventory_management.item.Category;
import com.rutik.inventory_management.item.Item;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;

//above java 17 we can use record for sending immutable data
public record InventoryRequest(
        @NotNull(message = "item id cannot be null")
        @PositiveOrZero(message = "item id must be greater or equal to zero")
        Integer itemId,

        @NotNull(message = "shelf id cannot be blank")
        @PositiveOrZero(message = "shelf id cannot be negative")
        Integer shelfId,

        @NotNull(message = "quantity cannot be null")
        @PositiveOrZero(message = "quantity must be greater or equal to zero")
        int itemQuantity
) {}
