package com.rutik.inventory_management.item;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

//no notation for repo as we are extending jpa repository
interface ItemRepo extends JpaRepository<Item, Long> {

    boolean existsBySku(String sku);

    @Override
    @EntityGraph(attributePaths = {"category","supplier"})
    List<Item> findAll();
}