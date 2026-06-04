package org.example.categorysample.dto;

public record UpdateCategoryRequest(
        String categoryName,
        String categoryDescription
) {
}
