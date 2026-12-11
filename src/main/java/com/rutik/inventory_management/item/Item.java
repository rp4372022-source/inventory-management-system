package com.rutik.inventory_management.item;

import com.rutik.inventory_management.supplier.Supplier;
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
    private Long id;

    @Column(nullable = false)
    private String name;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;

    @Column(nullable = false, precision = 10, scale = 2) //precision -> total digits , scale -> decimals
    private BigDecimal price;

    @Column(unique = true, nullable = false, length = 40)
    private String sku;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "supplier_id", nullable = false)
    private Supplier supplier;

    // constructor for saving items to db
    public Item(String name, Category category, BigDecimal price, String sku, Supplier supplier) {
        this.name = name;
        this.category = category;
        this.price = price;
        this.sku = sku;
        this.supplier = supplier;
    }
}
