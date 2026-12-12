package com.rutik.inventory_management.category;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {

    private CategoryRepo repo;
    private Enti
    public CategoryService(CategoryRepo repo){
        this.repo = repo;
    }

    public CategoryResponse add(CategoryRequest request){
        String categoryName = request.categoryName().toLowerCase();
        if(repo.existsByName(categoryName)){
            throw new CategoryAlreadyExistsException("Category already exist with name : "+categoryName);
        }
        Category category = new Category();
        category.setName(categoryName);
        category = repo.save(category);

        return new CategoryResponse(category.getId(),category.getName());
    }

    public CategoryResponse get(Long id){
        Category category = repo.findById(id).orElseThrow(
                () -> new CategoryNotFoundException("No category found with id :"+id)
        );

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
        return new CategoryResponse(category.getId(), category.getName());
    }

    public CategoryResponse delete(Long id){
        Category category = repo.findById(id).orElseThrow(
                () -> new CategoryNotFoundException("No category found with id :"+id)
        );
        repo.deleteById(id);
        return new CategoryResponse(category.getId(),category.getName());
    }

    public Category getReference(Long id) {
        return repo.getReferenceById(id);
    }

}
