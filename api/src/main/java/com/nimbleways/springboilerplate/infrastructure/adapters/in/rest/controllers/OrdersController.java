package com.nimbleways.springboilerplate.infrastructure.adapters.in.rest.controllers;

import com.nimbleways.springboilerplate.domain.ports.in.ProcessOrderUseCase;
import com.nimbleways.springboilerplate.domain.models.Order;
import com.nimbleways.springboilerplate.infrastructure.adapters.in.rest.dto.ProcessOrderResponse;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orders")
public class OrdersController {
    private final ProcessOrderUseCase processOrderUseCase;

    public OrdersController(ProcessOrderUseCase processOrderUseCase) {
        this.processOrderUseCase = processOrderUseCase;
    }

    @PostMapping("{orderId}/processOrder")
    @ResponseStatus(HttpStatus.OK)
    public ProcessOrderResponse processOrder(@PathVariable Long orderId) {
        Order order = processOrderUseCase.processOrder(orderId);
        return new ProcessOrderResponse(order.getId());
    }
}
