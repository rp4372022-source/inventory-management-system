package com.rutik.inventory_management.supplier;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record SupplierRequest(
        @NotNull(message = "name cannot be null")
        @NotBlank(message = "name cannot be blank")
        @Size(max = 150, message = "name length cannot be greater then 40")
        String name,

        @NotNull(message = "address cannot be null")
        @NotBlank(message = "address cannot be blank")
        String address,

        @NotNull(message = "contactPerson cannot be null")
        @NotBlank(message = "contactPerson cannot be blank")
        String contactPerson,

        @NotNull(message = "contactNumber cannot be null")
        @NotBlank(message = "contactNumber cannot be blank")
        String contactNumber,

        @NotNull(message = "email cannot be null")
        @NotBlank(message = "email cannot be blank")
        @Size(max = 100, message = "email length cannot be greater then 100")
        String email
) {
}
