package com.rutik.inventory_management.item;

import com.rutik.inventory_management.audit.EntityActionType;
import com.rutik.inventory_management.audit.EntityAuditService;
import com.rutik.inventory_management.audit.EntityType;
import com.rutik.inventory_management.category.CategoryService;
import com.rutik.inventory_management.item.exception.ItemAlreadyExistsException;
import com.rutik.inventory_management.item.exception.ItemNotFoundException;
import com.rutik.inventory_management.subcategory.SubCategory;
import com.rutik.inventory_management.subcategory.SubCategoryService;
import com.rutik.inventory_management.supplier.Supplier;
import com.rutik.inventory_management.supplier.SupplierService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@RequiredArgsConstructor
@Service
@Transactional(readOnly = true)
public class ItemService {

    private final ItemRepo repo;
    private final SubCategoryService subCategoryService;
    private final SupplierService supplierService;
    private final EntityAuditService entityAuditService;

    @Transactional
    public ItemResponse add(ItemRequest request) {
        ensureItemNotExistBySku(request.sku());

        SubCategory subCategory = subCategoryService.getEntityById(request.subCategoryId());
        Supplier supplier = supplierService.getEntityById(request.supplierId());

        Item item = repo.save(toItem(request, subCategory, supplier));

        entityAuditService.createSnapshot(
                "ADMIN",
                item.getId(),
                EntityType.ITEM,
                EntityActionType.CREATE
        );
        return toItemResponse(item);
    }

    public ItemResponse getById(Long id) {
        return toItemResponse(getEntityById(id));
    }

    public Page<ItemResponse> getAll(Pageable pageable) {
        return repo.findAll(pageable)
                .map(this::toItemResponse);
    }

    @Transactional
    public ItemResponse update(Long id, ItemRequest itemReq) {
        Item existingItem = getEntityById(id);

        existingItem.setName(itemReq.name());
        existingItem.setSubCategory(subCategoryService.getEntityById(itemReq.subCategoryId()));
        existingItem.setPrice(itemReq.price());
        existingItem.setSupplier(supplierService.getEntityById(itemReq.supplierId()));

        entityAuditService.createSnapshot(
                "ADMIN",
                existingItem.getId(),
                EntityType.ITEM,
                EntityActionType.UPDATE);

        return toItemResponse(existingItem);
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
    public Item toItem(ItemRequest request, SubCategory subCategory, Supplier supplier) {
        return new Item(
                request.name(),
                subCategory,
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
                item.getSubCategory() == null ? null : item.getSubCategory().getId(),
                item.getSubCategory() == null ? null : item.getSubCategory().getName(),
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

    private void ensureItemNotExistBySku(String sku){
        if (repo.existsBySku(sku)) {
            throw new ItemAlreadyExistsException("Item found with same sku :" + sku);
        }
    }
}
