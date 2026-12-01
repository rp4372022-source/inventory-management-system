package com.rutik.inventory_management.item;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
//@Data //don't user it, causes issues with JPA

@Getter
@Setter
@NoArgsConstructor //for spring/hibernate

@Entity
@Table(name = "items")
public class Item { // making class default cuz dto's can handle
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id; //changed from int to Integer so it can be null and can catch if not present
    private String name;
    private Category category;
    private BigDecimal price;
    private String sku;

    // constructor for saving items to db
    public Item(String name, Category category, BigDecimal price, String sku) {
        this.name = name;
        this.category = category;
        this.price = price;
        this.sku = sku;
    }
}
