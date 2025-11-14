package com.nimbleways.springboilerplate.domain.handlers.implementations;

import com.nimbleways.springboilerplate.domain.handlers.ProductStockHandler;
import com.nimbleways.springboilerplate.domain.models.Product;
import com.nimbleways.springboilerplate.domain.services.ProductStockService;
import com.nimbleways.springboilerplate.domain.services.implementations.NotificationService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@AllArgsConstructor
@Slf4j
public abstract class AbstarctProductStockHandler implements ProductStockHandler {
    private final ProductStockService productStockService;
    private final NotificationService notificationService;

    @Override
    public boolean isAvailable(Product product) {
        return productStockService.isInStock(product) && checkAvailability(product);
    }

    @Override
    public void handle(Product product) {
        log.info("Handling product: {}", product.getId());
        if (isAvailable(product)) {
            doHandle(product);
        }
        else {
            handleUnavailable(product);
        }
    }

    protected void doHandle(Product product) {
        productStockService.decreaseStock(product, 1);
    }

    protected void recordLeadTimeAndNotifyDelay(int leadTime, Product product) {
        productStockService.setLeadTime(product.getLeadTime(), product);
        notificationService.sendDelayNotification(leadTime, product.getName());
    }

    protected abstract boolean checkAvailability(Product product);

    protected ProductStockService getProductStockService() {
        return productStockService;
    }

    protected NotificationService getNotificationService() {
        return notificationService;
    }
}
