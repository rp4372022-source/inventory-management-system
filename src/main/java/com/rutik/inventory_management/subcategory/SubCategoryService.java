package com.rutik.inventory_management.subcategory;

import com.rutik.inventory_management.audit.EntityActionType;
import com.rutik.inventory_management.audit.EntityAuditService;
import com.rutik.inventory_management.audit.EntityType;
import com.rutik.inventory_management.category.Category;
import com.rutik.inventory_management.category.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class SubCategoryService {

    private final SubCategoryRepo repo;
    private final EntityAuditService entityAuditService;
    private final CategoryService categoryService;

    @Transactional
    public SubCategoryResponse add(SubCategoryRequest request){

        if(repo.existsByName(request.name())){
            throw new SubCategoryAlreadyExistsException("SubCategory already exist with name : "+request.name());
        }

        Category category = categoryService.getEntityById(request.categoryId());
        SubCategory subCategory = repo.save(new SubCategory(request.name(),category));

        entityAuditService.createSnapshot(
                "ADMIN",
                subCategory.getId(),
                EntityType.SUB_CATEGORY,
                EntityActionType.CREATE
        );

        return toSubCategoryResponse(subCategory);
    }

    public SubCategoryResponse get(Long id){
        SubCategory subCategory = getEntityById(id);
        return toSubCategoryResponse(subCategory);
    }

    public Page<SubCategoryResponse> getAll(Pageable pageable){
        return repo.findAll(pageable)
                .map(this::toSubCategoryResponse);
    }

    @Transactional
    public SubCategoryResponse updateName(Long id, String newSubCategoryName){
        SubCategory subCategory = getEntityById(id);

        if(subCategory.getName().equals(newSubCategoryName)){
            return toSubCategoryResponse(subCategory);
        }
        if(repo.existsByName(newSubCategoryName)){
            throw new SubCategoryAlreadyExistsException("SubCategory already exist with name : "+newSubCategoryName);
        }

        subCategory.setName(newSubCategoryName);

        entityAuditService.createSnapshot(
                "ADMIN",
                subCategory.getId(),
                EntityType.SUB_CATEGORY,
                EntityActionType.UPDATE_NAME
        );

        return toSubCategoryResponse(subCategory);
    }

    @Transactional
    public void delete(Long id){
        SubCategory category = getEntityById(id);
        repo.delete(category);

        entityAuditService.createSnapshot(
                "ADMIN",
                category.getId(),
                EntityType.SUB_CATEGORY,
                EntityActionType.DELETE
        );
    }

    public SubCategory getEntityById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new SubCategoryNotFoundException("No category found with id :"+id));
    }

    private SubCategoryResponse toSubCategoryResponse(SubCategory subCategory){
        return new SubCategoryResponse(
                subCategory.getId(),
                subCategory.getName(),
                subCategory.getCategory().getId(),
                subCategory.getCategory().getName()
        );
    }
}
