package com.nimbleways.springboilerplate.business.handlers.implementations;

import com.nimbleways.springboilerplate.business.services.ProductStockService;
import com.nimbleways.springboilerplate.business.services.implementations.NotificationService;
import com.nimbleways.springboilerplate.entities.Product;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component("expirableProductStockHandler")
public class ExpirableProductStockHandler extends AbstarctProductStockHandler {
    protected ExpirableProductStockHandler(ProductStockService productStockService, NotificationService notificationService) {
        super(productStockService, notificationService);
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
