package com.findmore.training.product;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductService {
    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }



    public List<ProductResponse> getAll() {
        return List.of();
    }

    public ProductResponse getById(Long id) {
        return null;
    }

    public ProductResponse create(CreateProductRequest request) {
        return null;
    }

    public ProductResponse update(Long id, UpdateProductRequest request) {
        return null;
    }

    public void delete(Long id) {
    }

    public List<ProductResponse> searchByName(String name) {
        return List.of();
    }

    public List<ProductResponse> lowStock(Integer limit) {
        return List.of();
    }
}
