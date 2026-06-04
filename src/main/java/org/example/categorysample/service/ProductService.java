package org.example.categorysample.service;

import org.example.categorysample.dto.ProductRequest;
import org.example.categorysample.dto.ProductResponse;
import org.example.categorysample.dto.UpdateProductRequest;

import java.util.List;

public interface ProductService {
    ProductResponse createProduct(ProductRequest request);

    List<ProductResponse> findAllProducts();

    ProductResponse findProductById(Integer id);

    ProductResponse updateProduct(Integer id, UpdateProductRequest request);

    boolean deleteProduct(Integer id);
}
