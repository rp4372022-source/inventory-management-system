package com.rutik.inventory_management.shelf;

import com.rutik.inventory_management.item.ItemResponseDTO;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
@Getter
@Setter

@Entity()
@Table(name="shelves")
public class Shelf {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "shelf_id")
    private int Id;
    private String shelfName;
//    private List<ItemResponseDTO> shelfItems;
    private int maxCapacity;

    public Shelf(){}

    //for saving shelf to db
    public Shelf(String shelfName, int maxCapacity) {
        this.shelfName = shelfName;
        this.maxCapacity = maxCapacity;
    }

}
