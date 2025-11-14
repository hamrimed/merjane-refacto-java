package com.nimbleways.springboilerplate.infrastructure.persistence;

import com.nimbleways.springboilerplate.domain.models.Order;
import com.nimbleways.springboilerplate.domain.spi.OrderDao;
import com.nimbleways.springboilerplate.infrastructure.persistence.entities.OrderEntity;
import com.nimbleways.springboilerplate.infrastructure.persistence.jpa.OrderRepository;
import com.nimbleways.springboilerplate.infrastructure.persistence.mappers.ProductMapper;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.stream.Collectors;

@AllArgsConstructor
@Component
public class JpaOrderDao implements OrderDao {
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
