package com.nimbleways.springboilerplate.domain.services;


import com.nimbleways.springboilerplate.domain.models.Product;

public interface ProductStockService {
    boolean isInStock(Product product);

    void decreaseStock(Product product, int quantity);

    void setOutOfStock(Product product);

    void setLeadTime(int leadTime, Product product);
}
