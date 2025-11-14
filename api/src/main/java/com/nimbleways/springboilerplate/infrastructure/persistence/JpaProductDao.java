package com.nimbleways.springboilerplate.infrastructure.persistence;

import com.nimbleways.springboilerplate.domain.models.Product;
import com.nimbleways.springboilerplate.domain.spi.ProductDao;
import com.nimbleways.springboilerplate.infrastructure.persistence.entities.ProductEntity;
import com.nimbleways.springboilerplate.infrastructure.persistence.jpa.ProductRepository;
import com.nimbleways.springboilerplate.infrastructure.persistence.mappers.ProductMapper;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@AllArgsConstructor
@Component
public class JpaProductDao implements ProductDao {
    private final ProductRepository productRepository;
    private ProductMapper productMapper;

    @Override
    public Optional<Product> findById(Long productId) {
        return productRepository.findById(productId).map(productMapper::toModel);
    }

    @Override
    public Optional<Product> findFirstByName(String name) {
        return productRepository.findFirstByName(name).map(productMapper::toModel);
    }

    @Override
    public Product save(Product product) {
        ProductEntity entity = productMapper.toEntity(product);
        var savedEntity = productRepository.save(entity);
        return productMapper.toModel(savedEntity);
    }

    @Override
    public void saveAll(List<Product> allProducts) {
        List<ProductEntity> entities = allProducts.stream()
                .map(productMapper::toEntity)
                .toList();
        productRepository.saveAll(entities);
    }
}
