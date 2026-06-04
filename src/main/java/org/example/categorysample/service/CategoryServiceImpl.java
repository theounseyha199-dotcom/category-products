package org.example.categorysample.service;

import org.example.categorysample.dto.CategoryRequest;
import org.example.categorysample.dto.CategoryResponse;
import org.example.categorysample.dto.ProductResponse;
import org.example.categorysample.dto.UpdateCategoryRequest;
import org.example.categorysample.entity.Category;
import org.example.categorysample.entity.Product;
import org.example.categorysample.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class CategoryServiceImpl implements CategoryService {
    private final CategoryRepository categoryRepository;

    public CategoryServiceImpl(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    private Category mapToEntity(CategoryRequest request) {
        Category category = new Category();
        category.setCategoryName(request.categoryName());
        category.setCategoryDescription(request.categoryDescription());
        return category;
    }

    private CategoryResponse mapToResponse(Category category) {
        return new CategoryResponse(
                category.getUuid(),
                category.getCategoryName(),
                category.getCategoryDescription(),
                category.getCreatedDate(),
                category.getProducts().stream()
                        .map(this::mapProductToResponse)
                        .toList()
        );
    }

    private ProductResponse mapProductToResponse(Product product) {
        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getDescription(),
                product.getPrice(),
                product.getCategoryUuid()
        );
    }

    @Override
    public CategoryResponse createCategory(CategoryRequest request) {
        var category = mapToEntity(request);
        category.setUuid(UUID.randomUUID().toString());
        category.setCreatedDate(LocalDateTime.now());
        return mapToResponse(categoryRepository.createCategory(category));
    }

    @Override
    public List<CategoryResponse> findAllCategories() {
        return categoryRepository.getAllCategories()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public CategoryResponse findCategoryByUuid(String uuid) {
        return mapToResponse(categoryRepository.findCategoryByUuid(uuid));
    }

    @Override
    public CategoryResponse updateCategory(String uuid, UpdateCategoryRequest request) {
        var existingCategory = categoryRepository.findCategoryByUuid(uuid);

        if (request.categoryName() != null) {
            existingCategory.setCategoryName(request.categoryName());
        }
        if (request.categoryDescription() != null) {
            existingCategory.setCategoryDescription(request.categoryDescription());
        }

        categoryRepository.updateCategory(existingCategory);
        return mapToResponse(existingCategory);
    }

    @Override
    public boolean deleteCategory(String uuid) {
        return categoryRepository.deleteCategoryByUuid(uuid);
    }
}
