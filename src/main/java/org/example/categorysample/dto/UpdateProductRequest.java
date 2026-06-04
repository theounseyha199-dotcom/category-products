package org.example.categorysample.dto;

public record UpdateProductRequest(
        String name,
        String description ,
        Float price,
        String categoryUuid
) {
}
