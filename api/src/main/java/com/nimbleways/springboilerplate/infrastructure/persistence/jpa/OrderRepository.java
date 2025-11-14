package com.nimbleways.springboilerplate.infrastructure.persistence.jpa;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nimbleways.springboilerplate.infrastructure.persistence.entities.OrderEntity;
import java.util.Optional;
import java.util.UUID;

public interface OrderRepository extends JpaRepository<OrderEntity, UUID> {
    Optional<OrderEntity> findById(Long orderId);
}
