package com.nimbleways.springboilerplate.domain.services.implementations;

import com.nimbleways.springboilerplate.domain.models.Product;
import com.nimbleways.springboilerplate.domain.ports.out.ProductRepositoryPort;
import com.nimbleways.springboilerplate.domain.services.NotificationService;
import com.nimbleways.springboilerplate.domain.services.ProductStockStrategy;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@AllArgsConstructor
@Slf4j
public abstract class AbstarctProductStockStrategy implements ProductStockStrategy {
    private final ProductRepositoryPort productRepository;
    private final NotificationService notificationService;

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

    @Override
    public boolean isAvailable(Product product) {
        return product.isInStock() && checkAvailability(product);
    }

    protected void doHandle(Product product) {
        product.decreaseStock(1);
        productRepository.save(product);
    }

    protected void recordLeadTimeAndNotifyDelay(int leadTime, Product product) {
        product.setLeadTime(leadTime);
        getProductRepository().save(product);
        notificationService.sendDelayNotification(leadTime, product.getName());
    }

    protected abstract boolean checkAvailability(Product product);

    protected NotificationService getNotificationService() {
        return notificationService;
    }

    protected ProductRepositoryPort getProductRepository() {
        return productRepository;
    }
}
