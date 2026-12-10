package com.rutik.inventory_management.supplier;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "supplier")
class Supplier {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    Long id;
    @Column(nullable = false)
    String name;

    String address;
    String contactPerson;
    String contactNumber;

    @Column(name="email",unique = true)
    String email;

    public Supplier(String name, String address, String contactPerson, String contactNumber, String email) {
        this.name = name;
        this.address = address;
        this.contactPerson = contactPerson;
        this.contactNumber = contactNumber;
        this.email = email;
    }
}
