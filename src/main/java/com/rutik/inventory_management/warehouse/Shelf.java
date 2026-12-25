package com.rutik.inventory_management.warehouse;

import jakarta.persistence.*;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name="shelves",
        uniqueConstraints = @UniqueConstraint(columnNames = {"warehouse_id","name"})
)
public class Shelf {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false) //optional false prevents from null mapping before hitting database
    @JoinColumn(name = "warehouse_id", nullable = false)
    private Warehouse warehouse;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    @PositiveOrZero
    private int maxCapacity;

    //for saving shelf to db
    public Shelf(Warehouse warehouse, String name, int maxCapacity) {
        this.warehouse = warehouse;
        this.name = name;
        this.maxCapacity = maxCapacity;
    }

}
