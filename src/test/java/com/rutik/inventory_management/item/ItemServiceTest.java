package com.rutik.inventory_management.item;

import com.rutik.inventory_management.audit.EntityActionType;
import com.rutik.inventory_management.audit.EntityAuditService;
import com.rutik.inventory_management.audit.EntityType;
import com.rutik.inventory_management.category.Category;
import com.rutik.inventory_management.category.CategoryService;
import com.rutik.inventory_management.subcategory.SubCategory;
import com.rutik.inventory_management.subcategory.SubCategoryService;
import com.rutik.inventory_management.supplier.Supplier;
import com.rutik.inventory_management.supplier.SupplierService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;

import static org.mockito.ArgumentMatchers.any;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ItemServiceTest {
    @Mock
    ItemRepo itemRepo;
    @Mock
    SubCategoryService subCategoryService;
    @Mock
    SupplierService supplierService;
    @Mock
    EntityAuditService entityAuditService;

    @InjectMocks
    ItemService service;

    @Test
    public void createItem_WithValidRequest_ReturnsItemResponse(){
        Category category = new Category("Electronics");
        SubCategory subCategory = new SubCategory("Mobile", category);
        subCategory.setId(1L);
        Supplier supplier = new Supplier("Rutik's Transportation","Navi-mumbai","Rutik","987643210","rt2112@gmail.com");
        supplier.setId(1L);

        ItemRequest itemRequest = new ItemRequest("mouse",1L,new BigDecimal(100),"ABC-DEF-GHI",1L);
        Item item = new Item(
                itemRequest.name(),
                subCategory,
                itemRequest.price(),
                itemRequest.sku(),
                supplier
        );
        item.setId(1L);

        when(subCategoryService.getEntityById(1L)).thenReturn(subCategory);
        when(supplierService.getEntityById(1L)).thenReturn(supplier);
        when(itemRepo.save(any(Item.class))).thenReturn(item);

        ItemResponse response = service.add(itemRequest);

        assertNotNull(response);
        assertEquals("mouse",response.name());
        assertEquals(1L, response.categoryId());
        assertEquals(1L,response.supplierId());
        assertEquals("ABC-DEF-GHI", response.sku());

        verify(itemRepo).save(any(Item.class));
        verify(entityAuditService).createSnapshot("ADMIN", 1L, EntityType.ITEM, EntityActionType.CREATE);
    }
}
