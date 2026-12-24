package com.rutik.inventory_management.warehouse;

import com.rutik.inventory_management.audit.EntityAudit;
import com.rutik.inventory_management.audit.EntityAuditService;
import com.rutik.inventory_management.warehouse.dto.ShelfRequest;
import com.rutik.inventory_management.warehouse.exception.ShelfAlreadyExistsException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ShelfServiceTest {
    @Mock private ShelfRepo repo;
    @Mock private WarehouseService warehouseService;
    @Mock private EntityAuditService entityAuditService;

    @InjectMocks private ShelfService shelfService;

    @Test
    public void createShelf_throwsShelfAlreadyExistsException(){

        ShelfRequest request = new ShelfRequest(2L,"Shelf-P1",20);

        when(repo.existsByWarehouse_IdAndNameIgnoreCase(request.warehouseId(),request.name())).thenReturn(true);

        ShelfAlreadyExistsException ex = assertThrows(
                ShelfAlreadyExistsException.class,
                () -> shelfService.add(request)
        );

        assertEquals("Shelf already exists in warehouse with name : Shelf-P1",ex.getMessage());

        verify(repo).existsByWarehouse_IdAndNameIgnoreCase(2L,"Shelf-P1");
        verify(repo, never()).save(any());
    }
}
