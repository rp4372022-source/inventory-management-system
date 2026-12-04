package com.rutik.inventory_management.item;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import com.rutik.inventory_management.category.Category;

import java.math.BigDecimal;
//@Data //don't user it, causes issues with JPA

@Getter
@Setter
@NoArgsConstructor //for spring/hibernate
@Entity
@Table(name = "items")
public class Item {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "item_id")
    private Integer id; //changed from int to Integer so it can be null and can catch if not present
    @Column(name = "item_name")
    private String name;

//    @Column(name = "item_category")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;
    @Column(name = "item_price")
    private BigDecimal price;
    @Column(name = "sku")
    private String sku;

    // constructor for saving items to db
    public Item(String name, Category category, BigDecimal price, String sku) {
        this.name = name;
        this.category = category;
        this.price = price;
        this.sku = sku;
    }
}
