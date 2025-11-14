package com.nimbleways.springboilerplate.infrastructure.webservies.controllers;

import com.nimbleways.springboilerplate.domain.api.OrderService;
import com.nimbleways.springboilerplate.domain.models.Order;
import com.nimbleways.springboilerplate.infrastructure.webservies.dto.ProcessOrderResponse;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orders")
public class OrdersController {
    private final OrderService orderService;

    public OrdersController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping("{orderId}/processOrder")
    @ResponseStatus(HttpStatus.OK)
    public ProcessOrderResponse processOrder(@PathVariable Long orderId) {
        Order order = orderService.processOrder(orderId);
        return new ProcessOrderResponse(order.getId());
    }
}
