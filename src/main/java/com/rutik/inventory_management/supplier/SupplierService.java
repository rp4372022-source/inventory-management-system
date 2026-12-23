package com.rutik.inventory_management.supplier;

import com.rutik.inventory_management.audit.EntityActionType;
import com.rutik.inventory_management.audit.EntityAuditService;
import com.rutik.inventory_management.audit.EntityType;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@RequiredArgsConstructor
@Service
@Transactional(readOnly = true)
public class SupplierService {

    private final SupplierRepo repo;
    private final EntityAuditService entityAuditService;

    @Transactional
    public SupplierResponse add(SupplierRequest request){
        if(repo.existsByEmail(request.email())){
            throw new SupplierAlreadyExistException("Supplier exist with supplier email : "+ request.email());
        }

        Supplier supplier = repo.save(toSupplier(request));
        entityAuditService.createSnapshot("ADMIN",supplier.getId(), EntityType.SUPPLIER, EntityActionType.CREATE);
        return toSupplierResponse(supplier);
    }

    public SupplierResponse getById(Long id){
        return toSupplierResponse(repo.findById(id).orElseThrow(
                () -> new SupplierNotFoundException("No supplier found with id : "+id)
        ));
    }

    public Page<SupplierResponse> getAll(Pageable pageable){
        return repo.findAll(pageable)
                .map(this::toSupplierResponse);
    }

    @Transactional
    public SupplierResponse update(Long id, SupplierRequest request){
        Supplier supplier = repo.findById(id).orElseThrow(
                () -> new SupplierNotFoundException("No supplier found with id : "+id)
        );
        supplier.setName(request.name());
        supplier.setAddress(request.address());
        supplier.setContactPerson(request.contactPerson());
        supplier.setContactNumber(request.contactNumber());
        supplier.setEmail(request.email());

        entityAuditService.createSnapshot("ADMIN",supplier.getId(), EntityType.SUPPLIER, EntityActionType.UPDATE);
        return toSupplierResponse(repo.save(supplier));
    }

    @Transactional
    public SupplierResponse delete(Long id) {
        Supplier supplier = repo.findById(id).orElseThrow(
                () -> new SupplierNotFoundException("No supplier found with id : "+id)
        );
        repo.deleteById(id);

        entityAuditService.createSnapshot("ADMIN",supplier.getId(), EntityType.SUPPLIER, EntityActionType.DELETE);
        return toSupplierResponse(supplier);
    }

    //helper methods
    private Supplier toSupplier(SupplierRequest request){
        return new Supplier(
                request.name(),
                request.address(),
                request.contactPerson(),
                request.contactNumber(),
                request.email()
        );
    }

    private SupplierResponse toSupplierResponse(Supplier supplier){
        return new SupplierResponse(
                supplier.getId(),
                supplier.getName(),
                supplier.getAddress(),
                supplier.getContactPerson(),
                supplier.getContactNumber(),
                supplier.getEmail()
        );
    }

    public Supplier getEntityById(Long id) {
        return repo.findById(id).orElseThrow(() -> new SupplierNotFoundException("No supplier found with id : "+id));
    }
}
