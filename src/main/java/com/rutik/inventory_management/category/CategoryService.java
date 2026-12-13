package com.rutik.inventory_management.category;

import com.rutik.inventory_management.audit.EntityActionType;
import com.rutik.inventory_management.audit.EntityAuditService;
import com.rutik.inventory_management.audit.EntityType;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class CategoryService {
    // making fields final so requiredargsconstructor can inject it
    private final CategoryRepo repo;
    private final EntityAuditService entityAuditService;

    public CategoryResponse add(CategoryRequest request){
        String categoryName = request.categoryName().toLowerCase();
        if(repo.existsByName(categoryName)){
            throw new CategoryAlreadyExistsException("Category already exist with name : "+categoryName);
        }
        Category category = new Category();
        category.setName(categoryName);
        category = repo.save(category);

        entityAuditService.createSnapShot("ADMIN",category.getId(),EntityType.CATEGORY, EntityActionType.CREATE);
        return new CategoryResponse(category.getId(),category.getName());
    }

    public CategoryResponse get(Long id){
        Category category = repo.findById(id).orElseThrow(
                () -> new CategoryNotFoundException("No category found with id :"+id)
        );
        //saving a
        return new CategoryResponse(category.getId(), category.getName());
    }

    public List<CategoryResponse> getAll(){
        return repo.findAll().stream()
                .map(c -> new CategoryResponse(c.getId(),c.getName()))
                .toList();
    }

    public CategoryResponse update(Long id, CategoryRequest request){

        Category category = repo.findById(id).orElseThrow(
                () -> new CategoryNotFoundException("No category found with id :"+id)
        );

        String categoryName = request.categoryName().toLowerCase();
        category.setName(categoryName);
        repo.save(category);

        entityAuditService.createSnapShot("ADMIN",category.getId(),EntityType.CATEGORY, EntityActionType.UPDATE);
        return new CategoryResponse(category.getId(), category.getName());
    }

    public CategoryResponse delete(Long id){
        Category category = repo.findById(id).orElseThrow(
                () -> new CategoryNotFoundException("No category found with id :"+id)
        );
        repo.deleteById(id);

        entityAuditService.createSnapShot("ADMIN",category.getId(),EntityType.CATEGORY, EntityActionType.DELETE);
        return new CategoryResponse(category.getId(),category.getName());
    }

    public Category getReference(Long id) {
        return repo.getReferenceById(id);
    }

    // for other services to access
    public Category getEntityById(Long id) {
        return repo.findById(id).orElseThrow(() -> new CategoryNotFoundException("No category found with id :"+id));
    }
}
