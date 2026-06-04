package org.example.categorysample.service;

import org.example.categorysample.dto.ProductRequest;
import org.example.categorysample.dto.ProductResponse;
import org.example.categorysample.dto.UpdateProductRequest;
import org.example.categorysample.entity.Product;
import org.example.categorysample.repository.CategoryRepository;
import org.example.categorysample.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.logging.Logger;

@Service
public class ProductServiceImpl implements ProductService {
    private static final Logger log = Logger.getLogger(ProductServiceImpl.class.getName());

    // inject the repository here
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private Integer nextId = 1004;

    public ProductServiceImpl(ProductRepository productRepository, CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }

    // mapToEntity
    private Product mapToEntity(ProductRequest request) {
        Product product = new Product();
        product.setName(request.name());
        product.setDescription(request.description());
        product.setPrice(request.price());
        product.setCategoryUuid(request.categoryUuid());

        return product;
    }
    // mapToResponse -> convert Entity to Response
    private ProductResponse mapToResponse(Product product) {
        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getDescription(),
                product.getPrice(),
                product.getCategoryUuid()
        );
    }

    @Override
    public ProductResponse createProduct(ProductRequest request) {
        // create entity product from the request
        var product = mapToEntity(request);
        categoryRepository.findCategoryByUuid(request.categoryUuid());
        // set static userID
        product.setUserId(1);
        product.setId(nextId++);
        var createdProduct = productRepository.createProduct(product);
        categoryRepository.addProductToCategory(createdProduct.getCategoryUuid(), createdProduct);
        return mapToResponse(createdProduct);

    }

    @Override
    public List<ProductResponse> findAllProducts() {
        return productRepository.getAllProducts()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public ProductResponse findProductById(Integer id) {
        var product =   productRepository.findProductById(id);
        if(product == null) {
            // throw not found exception, but skip it for now
            log.info("Product with id " + id + " not found");
            return null;
        }
        return mapToResponse(product);
    }

    @Override
    public ProductResponse updateProduct(Integer id , UpdateProductRequest request) {
        // find existing product
        var existingProduct = productRepository.findProductById(id);

        if(existingProduct == null) {
            log.info("Product with id " + id + " not found");
            // throw exception
            return null;
        }
        if(request.name()!=null)
            existingProduct.setName(request.name());
        if(request.description()!=null)
            existingProduct.setDescription(request.description());
        if(request.price()!=null)
            existingProduct.setPrice(request.price());
        if(request.categoryUuid()!=null) {
            categoryRepository.findCategoryByUuid(request.categoryUuid());
            existingProduct.setCategoryUuid(request.categoryUuid());
        }
        // update product
        productRepository.updateProduct(existingProduct);
        categoryRepository.removeProductFromCategories(existingProduct.getId());
        categoryRepository.addProductToCategory(existingProduct.getCategoryUuid(), existingProduct);
        return mapToResponse(existingProduct);
    }


    @Override
    public boolean deleteProduct(Integer id) {
        var deleted = productRepository.deleteProductById(id);
        if (deleted) {
            categoryRepository.removeProductFromCategories(id);
        }
        return deleted;
    }


}
