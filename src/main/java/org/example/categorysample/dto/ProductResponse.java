package org.example.categorysample.dto;

public record ProductResponse(
        Integer id ,
        String name,
        String description,
        Float price,
        String categoryUuid
) {
}
