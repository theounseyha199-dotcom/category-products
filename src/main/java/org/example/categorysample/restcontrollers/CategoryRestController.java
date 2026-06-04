package org.example.categorysample.restcontrollers;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.categorysample.dto.CategoryRequest;
import org.example.categorysample.dto.CategoryResponse;
import org.example.categorysample.dto.UpdateCategoryRequest;
import org.example.categorysample.service.CategoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/categories")
public class CategoryRestController {
    private final CategoryService categoryService;

    @GetMapping
    public List<CategoryResponse> getCategories() {
        return categoryService.findAllCategories();
    }

    @GetMapping("/{uuid}")
    public CategoryResponse getCategoryByUuid(@PathVariable String uuid) {
        return categoryService.findCategoryByUuid(uuid);
    }

    @PostMapping
    public CategoryResponse createCategory(@Valid @RequestBody CategoryRequest request) {
        return categoryService.createCategory(request);
    }

    @PatchMapping("/{uuid}")
    public CategoryResponse updateCategory(
            @PathVariable String uuid,
            @RequestBody UpdateCategoryRequest request
    ) {
        return categoryService.updateCategory(uuid, request);
    }

    @DeleteMapping("/{uuid}")
    public ResponseEntity<Void> deleteCategory(@PathVariable String uuid) {
        if (categoryService.deleteCategory(uuid)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
