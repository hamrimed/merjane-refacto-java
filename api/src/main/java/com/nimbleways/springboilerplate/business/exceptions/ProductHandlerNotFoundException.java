package com.nimbleways.springboilerplate.business.exceptions;


import com.nimbleways.springboilerplate.entities.ProductType;

public class ProductHandlerNotFoundException extends RuntimeException {
    public ProductHandlerNotFoundException(ProductType productType) {
        super("No product handler found for the product type: " + productType);
    }
}