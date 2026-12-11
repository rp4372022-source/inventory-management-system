package com.rutik.inventory_management.inventory;

import com.rutik.inventory_management.item.Item;
import com.rutik.inventory_management.warehouse.Shelf;
import jakarta.persistence.*;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(
        name = "inventory",
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_inventory_shelf_item", columnNames = {"shelf_id","item_id"})
        }
)
public class Inventory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; //helps jpa to differentiate btn null and 0

    @ManyToOne(fetch = FetchType.LAZY,optional = false) //optional - validation rule stating this Item must always have a Shelf
    @JoinColumn(name="shelf_id",nullable = false)
    private Shelf shelf;

    @ManyToOne(fetch = FetchType.LAZY,optional = false)
    @JoinColumn(name="item_id",nullable = false)
    private Item item;

    @Column(name = "item_quantity", nullable = false)
    @PositiveOrZero
    private Integer quantity;

    //to store inv in db
    public Inventory(Shelf shelf, Item item, Integer quantity) {
        this.shelf = shelf;
        this.item = item;
        this.quantity = quantity;
    }
}
