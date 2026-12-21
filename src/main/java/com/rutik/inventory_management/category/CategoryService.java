package com.rutik.inventory_management.category;

import com.rutik.inventory_management.audit.EntityActionType;
import com.rutik.inventory_management.audit.EntityAuditService;
import com.rutik.inventory_management.audit.EntityType;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CategoryService {

    private final CategoryRepo repo;
    private final EntityAuditService entityAuditService;

    @Transactional
    public CategoryResponse add(CategoryRequest request){
        String categoryName = request.categoryName().toLowerCase().strip();
        if(repo.existsByName(categoryName)){
            throw new CategoryAlreadyExistsException("Category already exist with name : "+categoryName);
        }

        Category category = repo.save(new Category(categoryName));

        entityAuditService.createSnapshot(
                "ADMIN",
                category.getId(),
                EntityType.CATEGORY,
                EntityActionType.CREATE
        );

        return new CategoryResponse(category.getId(),category.getName());
    }

    public CategoryResponse get(Long id){
        Category category = getEntityById(id);
        return new CategoryResponse(category.getId(), category.getName());
    }
    public Page<CategoryResponse> getAll(Pageable pageable){
        return repo.findAll(pageable)
                .map(c -> new CategoryResponse(c.getId(), c.getName())); //page itself has built in map so no need to collect
    }

    @Transactional
    public CategoryResponse update(Long id, CategoryRequest request){

        Category category = getEntityById(id);
        String categoryName = request.categoryName().toLowerCase().strip();
        if(category.getName().equals(categoryName)){
            return new CategoryResponse(category.getId(), category.getName());
        }
        if(repo.existsByName(categoryName)){
            throw new CategoryAlreadyExistsException("Category already exist with name : "+categoryName);
        }

        category.setName(categoryName);

        entityAuditService.createSnapshot(
                "ADMIN",
                category.getId(),
                EntityType.CATEGORY,
                EntityActionType.UPDATE
        );

        return new CategoryResponse(category.getId(), category.getName());
    }

    @Transactional
    public void delete(Long id){
        Category category = getEntityById(id);
        repo.delete(category);

        entityAuditService.createSnapshot(
                "ADMIN",
                category.getId(),
                EntityType.CATEGORY,
                EntityActionType.DELETE
        );
    }

    public Category getEntityById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new CategoryNotFoundException("No category found with id :"+id));
    }
}
