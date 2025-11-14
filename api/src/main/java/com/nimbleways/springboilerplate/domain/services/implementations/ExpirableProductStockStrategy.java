package com.nimbleways.springboilerplate.domain.services.implementations;

import com.nimbleways.springboilerplate.domain.config.DomainComponent;
import com.nimbleways.springboilerplate.domain.models.Product;
import com.nimbleways.springboilerplate.domain.models.ProductTypeEnum;
import com.nimbleways.springboilerplate.domain.ports.out.ProductRepositoryPort;
import com.nimbleways.springboilerplate.domain.services.NotificationService;

import java.time.LocalDate;

@DomainComponent
public class ExpirableProductStockStrategy extends AbstarctProductStockStrategy {
    public ExpirableProductStockStrategy(ProductRepositoryPort productRepository, NotificationService notificationService) {
        super(productRepository, notificationService);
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
        product.setOutOfStock();
        getProductRepository().save(product);
    }

    private boolean isNotExpired(Product product) {
        return product.getExpiryDate().isAfter(LocalDate.now());
    }
}
