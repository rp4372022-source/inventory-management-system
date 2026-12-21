package com.rutik.inventory_management.inventory;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

public record InventoryRequest( //above java 17 we can use record for sending immutable data
        @NotNull(message = "item id cannot be null")
        @Positive(message = "item id must be greater than zero")
        Long itemId,

        @NotNull(message = "shelf id cannot be blank")
        @Positive(message = "shelf id must be greater than zero")
        Long shelfId,

        @NotNull(message = "quantity cannot be null")
        @PositiveOrZero(message = "quantity must be greater or equal to zero")
        Long itemQuantity
) {}
