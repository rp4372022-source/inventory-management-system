package com.rutik.inventory_management.inventory;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

public record InventoryRequest( //above java 17 we can use record for sending immutable data
        @NotNull(message = "item id required")
        @Positive(message = "item id must be positive")
        Long itemId,

        @NotNull(message = "shelf id required")
        @Positive(message = "shelf id must be positive")
        Long shelfId,

        @NotNull(message = "quantity required")
        @PositiveOrZero(message = "quantity must be greater or equal to zero")
        Long itemQuantity
) {}
