package com.nimbleways.springboilerplate.domain.exceptions;

public class OrderNotFoundException extends RuntimeException {
    public OrderNotFoundException(Long orderId) {
        super("OrderEntity not found with id: " + orderId);
    }
}