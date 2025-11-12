package com.nimbleways.springboilerplate.business.handlers;

import com.nimbleways.springboilerplate.entities.Product;

public interface ProductStockHandler {
    boolean isAvailable(Product product);
    void handle(Product product);
    void handleUnavailable(Product product);
}
