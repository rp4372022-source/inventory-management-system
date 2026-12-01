package com.rutik.inventory_management.item;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ItemRepo extends JpaRepository<Item, Integer> {

    Item getItemByItemId(long id);

    Item getItemBySku(String sku);
}