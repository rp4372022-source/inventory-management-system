package com.rutik.inventory_management.supplier;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class SupplierService {

    private SupplierRepo repo;

    public SupplierService(SupplierRepo repo) {
        this.repo = repo;
    }

    @Transactional
    public SupplierResponse add(SupplierRequest request){
        if(repo.existsByEmail(request.email())){
            throw new SupplierAlreadyExistException("Supplier exist with supplier email : "+ request.email());
        }
        return toSupplierResponse(repo.save(toSupplier(request)));
    }

    public SupplierResponse getById(Long id){
        return toSupplierResponse(repo.findById(id).orElseThrow(
                () -> new SupplierNotFoundException("No supplier found with id : "+id)
        ));
    }

    public List<SupplierResponse> getAll(){
        return repo.findAll().stream().map(this::toSupplierResponse).toList();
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

        return toSupplierResponse(repo.save(supplier));
    }

    @Transactional
    public SupplierResponse delete(Long id) {
        Supplier supplier = repo.findById(id).orElseThrow(
                () -> new SupplierNotFoundException("No supplier found with id : "+id)
        );
        repo.deleteById(id);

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

    public Supplier getReference(Long id) {
        if(!repo.existsById(id)){
            throw new SupplierNotFoundException("No supplier found with id : "+id);
        }
        return repo.getReferenceById(id);
    }
}
