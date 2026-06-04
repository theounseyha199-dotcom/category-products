package org.example.categorysample.dto;

import java.time.LocalDateTime;
import java.util.List;

public record CategoryResponse(
        String uuid,
        String categoryName,
        String categoryDescription,
        LocalDateTime createdDate,
        List<ProductResponse> products
) {
}
