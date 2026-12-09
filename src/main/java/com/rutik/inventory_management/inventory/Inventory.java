package com.rutik.inventory_management.inventory;

import com.rutik.inventory_management.item.Item;
import com.rutik.inventory_management.warehouse.Shelf;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
public class Inventory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer inventoryId; //helps jpa to differenciate btn null and 0

    @ManyToOne(fetch = FetchType.LAZY,optional = false)
    @JoinColumn(name="shelf_id",nullable = false)
    private Shelf shelf;

    @ManyToOne(fetch = FetchType.LAZY,optional = false)
    @JoinColumn(name="item_id",nullable = false)
    private Item item;

    @Column(name = "item_quantity")
    private Integer itemQuantity;
}
