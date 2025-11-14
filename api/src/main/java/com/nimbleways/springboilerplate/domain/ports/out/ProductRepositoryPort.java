package com.nimbleways.springboilerplate.domain.ports.out;

import com.nimbleways.springboilerplate.domain.models.Product;

import java.util.List;
import java.util.Optional;

public interface ProductRepositoryPort {
    Optional<Product> findById(Long productId);

    Optional<Product> findFirstByName(String name);

    Product save(Product product);

    void saveAll(List<Product> allProducts);
}
