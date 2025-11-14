package com.nimbleways.springboilerplate.domain.handlers.implementations;

import com.nimbleways.springboilerplate.domain.config.DomainComponent;
import com.nimbleways.springboilerplate.domain.models.Product;
import com.nimbleways.springboilerplate.domain.models.ProductTypeEnum;
import com.nimbleways.springboilerplate.domain.services.ProductStockService;
import com.nimbleways.springboilerplate.domain.services.implementations.NotificationService;

import java.time.LocalDate;

@DomainComponent
public class ExpirableProductStockHandler extends AbstarctProductStockHandler {
    protected ExpirableProductStockHandler(ProductStockService productStockService, NotificationService notificationService) {
        super(productStockService, notificationService);
    }

    @Override
    public boolean supports(Product product) {
        return product.getType() == ProductTypeEnum.EXPIRABLE;
    }

    @Override
    public boolean checkAvailability(Product product) {
        return isNotExpired(product);
    }

    @Override
    public void handleUnavailable(Product product) {
        getNotificationService().sendExpirationNotification(product.getName(), product.getExpiryDate());
        getProductStockService().setOutOfStock(product);
    }

    private boolean isNotExpired(Product product) {
        return product.getExpiryDate().isAfter(LocalDate.now());
    }
}
