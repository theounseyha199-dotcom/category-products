package org.example.categorysample.service;

import org.example.categorysample.dto.CategoryRequest;
import org.example.categorysample.dto.CategoryResponse;
import org.example.categorysample.dto.UpdateCategoryRequest;

import java.util.List;

public interface CategoryService {
    CategoryResponse createCategory(CategoryRequest request);

    List<CategoryResponse> findAllCategories();

    CategoryResponse findCategoryByUuid(String uuid);

    CategoryResponse updateCategory(String uuid, UpdateCategoryRequest request);

    boolean deleteCategory(String uuid);
}
