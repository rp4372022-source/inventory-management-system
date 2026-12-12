package com.rutik.inventory_management.item;

import com.rutik.inventory_management.audit.EntityActionType;
import com.rutik.inventory_management.audit.EntityAuditService;
import com.rutik.inventory_management.audit.EntityType;
import com.rutik.inventory_management.category.CategoryService;
import com.rutik.inventory_management.item.exception.ItemAlreadyExistsException;
import com.rutik.inventory_management.item.exception.ItemNotFoundException;
import com.rutik.inventory_management.supplier.SupplierService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Locale;

@RequiredArgsConstructor
@Service
public class ItemService {

    private final ItemRepo repo;
    private final CategoryService categoryService;
    private final SupplierService supplierService;
    private final EntityAuditService entityAuditService;

    @Transactional
    public ItemResponse add(ItemRequest request){
        if(repo.existsBySku(request.sku())){
            throw new ItemAlreadyExistsException("Item found with same sku :" +request.sku());
        }

        Item item = repo.save(toItem(request));
        entityAuditService.createSnapShot("ADMIN",item.getId(), EntityType.ITEM, EntityActionType.CREATE);
        return toItemResponse(item);
    }

    public ItemResponse getById(Long id){
        Item item = repo.findById(id).orElseThrow(
                () -> new ItemNotFoundException("No item found with id : " + id)
        );

        return toItemResponse(item);
    }

    public List<ItemResponse> getAll(){
        return repo.findAll()
                .stream()
                .map(this::toItemResponse)
                .toList();
    }

    @Transactional
    public ItemResponse update(Long id, ItemRequest itemReq){
        //fetch existing item
        Item existingItem = repo.findById(id).orElseThrow(
                () -> new ItemNotFoundException("No item found with id : "+id)
        );

        //updating parameters
        existingItem.setName(itemReq.name());
        existingItem.setCategory(categoryService.getReference(itemReq.categoryId()));
        existingItem.setPrice(itemReq.price());
        existingItem.setSku(itemReq.sku());
        existingItem.setSupplier(supplierService.getReference(itemReq.supplierId()));

        //saving updated item to repo
        entityAuditService.createSnapShot("ADMIN",existingItem.getId(), EntityType.ITEM, EntityActionType.UPDATE);
        return toItemResponse(repo.save(existingItem));
    }

    @Transactional
    public ItemResponse deleteById(Long id){
        Item deletedItem = repo.findById(id).orElseThrow(
                () -> new ItemNotFoundException("No item found with id : "+id)
        );

        repo.deleteById(id);
        entityAuditService.createSnapShot("ADMIN",deletedItem.getId(), EntityType.ITEM, EntityActionType.DELETE);
        return toItemResponse(deletedItem);
    }

    // helper method to convert item req to item
    public Item toItem(ItemRequest request){
        return new Item(
                request.name(),
                categoryService.getReference(request.categoryId()),
                request.price(),
                request.sku(),
                supplierService.getReference(request.supplierId())
        );
    }

    // helper method to convert item to response
    private ItemResponse toItemResponse(Item item){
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

    public Item getItemReference(Long id){
        if(!repo.existsById(id)){
            throw new ItemNotFoundException("No item found with id : "+id);
        }
        return repo.getReferenceById(id);
    }
}
