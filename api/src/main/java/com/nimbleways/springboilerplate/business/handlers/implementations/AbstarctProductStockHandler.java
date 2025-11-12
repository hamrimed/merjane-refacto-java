package com.nimbleways.springboilerplate.business.handlers.implementations;

import com.nimbleways.springboilerplate.business.handlers.ProductStockHandler;
import com.nimbleways.springboilerplate.business.services.ProductStockService;
import com.nimbleways.springboilerplate.business.services.implementations.NotificationService;
import com.nimbleways.springboilerplate.entities.Product;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public abstract class AbstarctProductStockHandler implements ProductStockHandler {
    private static final Logger LOG = LoggerFactory.getLogger(AbstarctProductStockHandler.class);
    private final ProductStockService productStockService;
    private final NotificationService notificationService;

    protected AbstarctProductStockHandler(ProductStockService productStockService, NotificationService notificationService) {
        this.productStockService = productStockService;
        this.notificationService = notificationService;
    }

    @Override
    public boolean isAvailable(Product product) {
        return productStockService.isInStock(product) && checkAvailability(product);
    }

    @Override
    public void handle(Product product) {
        LOG.info("Handling product: {}", product.getId());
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
