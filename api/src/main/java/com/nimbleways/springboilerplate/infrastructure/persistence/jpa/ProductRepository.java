package com.nimbleways.springboilerplate.infrastructure.persistence.jpa;

import com.nimbleways.springboilerplate.infrastructure.persistence.entities.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface ProductRepository extends JpaRepository<ProductEntity, UUID> {
    Optional<ProductEntity> findById(Long productId);

    Optional<ProductEntity> findFirstByName(String name);
}
