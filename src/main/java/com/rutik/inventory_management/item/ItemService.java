package com.rutik.inventory_management.item;

import com.rutik.inventory_management.audit.EntityActionType;
import com.rutik.inventory_management.audit.EntityAuditService;
import com.rutik.inventory_management.audit.EntityType;
import com.rutik.inventory_management.category.Category;
import com.rutik.inventory_management.category.CategoryService;
import com.rutik.inventory_management.item.exception.ItemAlreadyExistsException;
import com.rutik.inventory_management.item.exception.ItemNotFoundException;
import com.rutik.inventory_management.supplier.Supplier;
import com.rutik.inventory_management.supplier.SupplierService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@RequiredArgsConstructor
@Service
public class ItemService {

    private final ItemRepo repo;
    private final CategoryService categoryService;
    private final SupplierService supplierService;
    private final EntityAuditService entityAuditService;

    @Transactional
    public ItemResponse add(ItemRequest request) {
        if (repo.existsBySku(request.sku())) {
            throw new ItemAlreadyExistsException("Item found with same sku :" + request.sku());
        }

        Category category = categoryService.getEntityById(request.categoryId());
        Supplier supplier = supplierService.getEntityById(request.supplierId());

        Item item = repo.save(toItem(request, category, supplier));

        entityAuditService.createSnapshot(
                "ADMIN",
                item.getId(),
                EntityType.ITEM,
                EntityActionType.CREATE
        );
        return toItemResponse(item);
    }

    @Transactional(readOnly = true) //so everything loads in 1 go with entity graph
    public ItemResponse getById(Long id) {
        return toItemResponse(getEntityById(id));
    }

    @Transactional(readOnly = true)
    public Page<ItemResponse> getAll(Pageable pageable) {
        return repo.findAll(pageable)
                .map(this::toItemResponse);
    }

    @Transactional
    public ItemResponse update(Long id, ItemRequest itemReq) {
        //fetch existing item
        Item existingItem = getEntityById(id);

        //updating parameters
        existingItem.setName(itemReq.name());
        existingItem.setCategory(categoryService.getEntityById(itemReq.categoryId()));
        existingItem.setPrice(itemReq.price());
        existingItem.setSupplier(supplierService.getEntityById(itemReq.supplierId()));

        //creating snapshot and returning item response
        entityAuditService.createSnapshot(
                "ADMIN",
                existingItem.getId(),
                EntityType.ITEM,
                EntityActionType.UPDATE);

        return toItemResponse(existingItem);
        //no need for repo.save() , hibernate handles via dirty checking (only when @Transactional is there)
    }

    @Transactional
    public void deleteById(Long id) {
        Item item = getEntityById(id);
        repo.delete(item);
        entityAuditService.createSnapshot(
                "ADMIN",
                item.getId(),
                EntityType.ITEM,
                EntityActionType.DELETE
        );
    }

    // helper method to convert item req to item
    public Item toItem(ItemRequest request, Category category, Supplier supplier) {
        return new Item(
                request.name(),
                category,
                request.price(),
                request.sku(),
                supplier
        );
    }

    // helper method to convert item to response
    // as mapper should be dumb removing calling from here
    private ItemResponse toItemResponse(Item item) {
        return new ItemResponse(
                item.getId(),
                item.getName(),
                item.getCategory().getId(),
                item.getCategory().getName(),
                item.getPrice(),
                item.getSku(),
                item.getSupplier().getId(),
                item.getSupplier().getName()
        );
    }

    // helper method so other services can access Item
    public Item getEntityById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ItemNotFoundException("No item found with id : " + id));
    }
}
