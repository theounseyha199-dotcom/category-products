package org.example.categorysample.repository;

import org.example.categorysample.entity.Category;
import org.example.categorysample.entity.Product;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

@Repository
public class CategoryRepository {
    private final List<Category> categoryList = new ArrayList<>() {{
        add(new Category(
                "cat-1001",
                "Drink",
                "Cold and soft drinks",
                LocalDateTime.now(),
                new ArrayList<>(List.of(
                        new Product(1001, "Cocacola", "Nice when cool", 23.4f, 2, "cat-1001"),
                        new Product(1002, "Fanta", " Fantastic Drink", 0.75f, 4, "cat-1001"),
                        new Product(1003, "Sting", "Unlimited Sweetness ", 0.65f, 4, "cat-1001")
                ))
        ));
        add(new Category("cat-1002", "Snack", "Quick packaged snacks", LocalDateTime.now(), new ArrayList<>()));
        add(new Category("cat-1003", "Grocery", "Daily grocery items", LocalDateTime.now(), new ArrayList<>()));
    }};

    public List<Category> getAllCategories() {
        return categoryList;
    }

    public Category createCategory(Category category) {
        categoryList.add(category);
        return category;
    }

    public Category findCategoryByUuid(String uuid) {
        return categoryList.stream()
                .filter(category -> category.getUuid().equals(uuid))
                .findFirst()
                .orElseThrow(
                        () -> new NoSuchElementException("Category with UUID=" + uuid + " Not Found!")
                );
    }

    public Category updateCategory(Category updatedCategory) {
        for (int i = 0; i < categoryList.size(); i++) {
            var category = categoryList.get(i);
            if (category.getUuid().equals(updatedCategory.getUuid())) {
                categoryList.set(i, updatedCategory);
                return updatedCategory;
            }
        }
        return null;
    }

    public Product addProductToCategory(String uuid, Product product) {
        var category = findCategoryByUuid(uuid);
        category.getProducts().add(product);
        return product;
    }

    public void removeProductFromCategories(Integer productId) {
        categoryList.forEach(category ->
                category.getProducts().removeIf(product -> product.getId() == productId)
        );
    }

    public boolean deleteCategoryByUuid(String uuid) {
        return categoryList.removeIf(category -> category.getUuid().equals(uuid));
    }
}
