package com.nimbleways.springboilerplate.domain.ports.in;

import com.nimbleways.springboilerplate.domain.models.Order;

public interface ProcessOrderUseCase {
    Order processOrder(Long orderId);
}
