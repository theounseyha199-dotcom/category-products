package org.example.categorysample.dto;

import jakarta.validation.constraints.NotBlank;

public record CategoryRequest(
        @NotBlank(message = "category name is required")
        String categoryName,
        @NotBlank(message = "category description is required")
        String categoryDescription
) {
}
