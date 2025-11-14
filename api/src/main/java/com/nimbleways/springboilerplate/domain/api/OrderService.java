package com.nimbleways.springboilerplate.domain.api;

import com.nimbleways.springboilerplate.domain.models.Order;

public interface OrderService {
    Order processOrder(Long orderId);
}
