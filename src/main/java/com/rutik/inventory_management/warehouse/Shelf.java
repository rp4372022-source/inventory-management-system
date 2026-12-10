package com.rutik.inventory_management.warehouse;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name="shelves")
public class Shelf {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "shelf_id")
    private int Id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "warehouse_id", nullable = false)
    private Warehouse warehouse;
    private String shelfName;
    private int maxCapacity;

    //for saving shelf to db
    public Shelf(Warehouse warehouse, String shelfName, int maxCapacity) {
        this.warehouse = warehouse;
        this.shelfName = shelfName;
        this.maxCapacity = maxCapacity;
    }

}
