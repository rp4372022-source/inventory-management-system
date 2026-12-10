package com.rutik.inventory_management.warehouse;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
@Entity
class Warehouse {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name ="warehouse_id")
    Long Id;

    @Column(name = "warehouse_name")
    String name;

    @Column(name = "warehouse_code")
    String code;

    Warehouse(String name, String code){
        this.name = name;
        this.code = code;
    }
}
