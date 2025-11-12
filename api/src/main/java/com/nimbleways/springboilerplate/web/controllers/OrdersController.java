package com.nimbleways.springboilerplate.web.controllers;

import com.nimbleways.springboilerplate.business.services.OrderService;
import com.nimbleways.springboilerplate.entities.Order;
import com.nimbleways.springboilerplate.web.dto.order.ProcessOrderResponse;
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
