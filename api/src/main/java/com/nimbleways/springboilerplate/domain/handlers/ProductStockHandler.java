package com.nimbleways.springboilerplate.domain.handlers;


import com.nimbleways.springboilerplate.domain.models.Product;

public interface ProductStockHandler {
    boolean supports(Product product);
    boolean isAvailable(Product product);
    void handle(Product product);
    void handleUnavailable(Product product);
}
