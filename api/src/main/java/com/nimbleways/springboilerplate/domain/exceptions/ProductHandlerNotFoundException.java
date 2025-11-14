package com.nimbleways.springboilerplate.domain.exceptions;


import com.nimbleways.springboilerplate.domain.models.ProductTypeEnum;

public class ProductHandlerNotFoundException extends RuntimeException {
    public ProductHandlerNotFoundException(ProductTypeEnum productType) {
        super("No product handler found for the product type: " + productType);
    }
}