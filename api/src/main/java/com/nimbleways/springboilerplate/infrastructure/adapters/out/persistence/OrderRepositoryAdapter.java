package com.nimbleways.springboilerplate.infrastructure.adapters.out.persistence;

import com.nimbleways.springboilerplate.domain.models.Order;
import com.nimbleways.springboilerplate.domain.ports.out.OrderRepositoryPort;
import com.nimbleways.springboilerplate.infrastructure.adapters.out.persistence.jpa.entities.OrderEntity;
import com.nimbleways.springboilerplate.infrastructure.adapters.out.persistence.jpa.repositories.OrderRepository;
import com.nimbleways.springboilerplate.infrastructure.adapters.out.persistence.mappers.ProductMapper;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.stream.Collectors;

@AllArgsConstructor
@Component
public class OrderRepositoryAdapter implements OrderRepositoryPort {
    private final OrderRepository orderRepository;
    private ProductMapper productMapper;

    @Override
    public Optional<Order> findById(Long orderId) {
        return orderRepository.findById(orderId)
                .map(this::map);
    }

    private Order map(OrderEntity entity) {
        return Order.builder()
                .id(entity.getId())
                .items(
                        entity.getItems().stream()
                                .map(productMapper::toModel)
                                .collect(Collectors.toSet())
                )
                .build();
    }
}
