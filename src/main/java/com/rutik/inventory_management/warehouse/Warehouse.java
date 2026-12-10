package com.rutik.inventory_management.warehouse;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "warehouses")
class Warehouse {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long Id;

    @Column(nullable = false)
    String name;

    @Column(nullable = false, unique = true)
    String code;

    //constructure to save it to db
    Warehouse(String name, String code){
        this.name = name;
        this.code = code;
    }
}
