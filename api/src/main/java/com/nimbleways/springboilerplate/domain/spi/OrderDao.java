package com.nimbleways.springboilerplate.domain.spi;

import com.nimbleways.springboilerplate.domain.models.Order;

import java.util.Optional;

public interface OrderDao {
    Optional<Order> findById(Long orderId);
}
