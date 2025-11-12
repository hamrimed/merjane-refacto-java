package com.nimbleways.springboilerplate.business.services;

import com.nimbleways.springboilerplate.entities.Product;

public interface ProductStockService {
    boolean isInStock(Product product);

    void decreaseStock(Product product, int quantity);

    void setOutOfStock(Product product);

    void setLeadTime(int leadTime, Product product);
}
