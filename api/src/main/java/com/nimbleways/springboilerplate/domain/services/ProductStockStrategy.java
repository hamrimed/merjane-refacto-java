package com.nimbleways.springboilerplate.domain.services;


import com.nimbleways.springboilerplate.domain.models.Product;

public interface ProductStockStrategy {
    boolean supports(Product product);
    boolean isAvailable(Product product);
    void handle(Product product);
    void handleUnavailable(Product product);
}
