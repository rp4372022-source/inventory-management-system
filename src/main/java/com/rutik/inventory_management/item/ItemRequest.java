package com.rutik.inventory_management.item;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record ItemRequest( //request by user
    @NotBlank(message = "Item name cannot be null")
    String name,

    @NotNull(message = "category id cannot be null")
    @PositiveOrZero(message = "category id cannot be negative")
    Long categoryId,

    @NotNull(message = "price cannot be null")
    @PositiveOrZero(message = "price cannot be negative")
    BigDecimal price,

    @NotNull(message = "sku cannot be null")
    @NotBlank(message = "sku cannot be blank")
    @Size(max = 40, message = "sku length cannot be greater then 40")
    String sku,

   @NotNull(message = "category id cannot be null")
   @PositiveOrZero(message = "category id cannot be negative")
   Long supplierId

) { }
