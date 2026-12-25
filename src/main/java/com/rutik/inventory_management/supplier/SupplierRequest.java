package com.rutik.inventory_management.supplier;

import jakarta.validation.constraints.*;

public record SupplierRequest(
        @NotBlank(message = "name cannot be blank")
        @Size(max = 150, message = "name length must between 1 to 150")
        String name,

        @NotBlank(message = "address cannot be blank")
        String address,

        @NotBlank(message = "contactPerson cannot be blank")
        String contactPerson,

        @NotBlank(message = "contactNumber cannot be blank")
        @Pattern(regexp = "^[0-9]{10}$",message = "contactNumber must be 10 digits")
        String contactNumber,

        @NotBlank(message = "email cannot be blank")
        @Email(message = "Invalid email format")
        @Size(max = 100, message = "email length range must between 1 to 100")
        String email
) {
        public SupplierRequest{
                name = (name == null) ? null : name.strip().replaceAll("\\s+"," ");
                address = (address == null) ? null : address.strip();
                contactPerson = (contactPerson == null) ? null : contactPerson.strip();
                contactNumber = (contactNumber == null) ? null : contactNumber.strip();
                email = (email == null) ? null : email.strip().toLowerCase();
        }
}
