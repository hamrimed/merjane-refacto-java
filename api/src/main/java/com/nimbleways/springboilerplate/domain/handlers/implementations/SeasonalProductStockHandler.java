package com.nimbleways.springboilerplate.domain.handlers.implementations;

import com.nimbleways.springboilerplate.domain.config.DomainComponent;
import com.nimbleways.springboilerplate.domain.models.Product;
import com.nimbleways.springboilerplate.domain.models.ProductTypeEnum;
import com.nimbleways.springboilerplate.domain.services.ProductStockService;
import com.nimbleways.springboilerplate.domain.services.implementations.NotificationService;

import java.time.LocalDate;

@DomainComponent
public class SeasonalProductStockHandler extends AbstarctProductStockHandler {

    protected SeasonalProductStockHandler(ProductStockService productStockService, NotificationService notificationService) {
        super(productStockService, notificationService);
    }

    @Override
    public boolean checkAvailability(Product product) {
        return isInSeason(product, LocalDate.now());
    }

    @Override
    public boolean supports(Product product) {
        return product.getType() == ProductTypeEnum.SEASONAL;
    }

    @Override
    public void handleUnavailable(Product product) {
        if (isOutOfStockForRestOfSeason(product)) {
            getNotificationService().sendOutOfStockNotification(product.getName());
            getProductStockService().setOutOfStock(product);
        } else if (isBeforeSeasonStart(product)) {
            getNotificationService().sendOutOfStockNotification(product.getName());
        } else {
            // Product is in season but out of stock  notify about delay
             recordLeadTimeAndNotifyDelay(product.getLeadTime(), product);
        }
    }

    private boolean isOutOfStockForRestOfSeason(Product product) {
        LocalDate expectedRestockDate = LocalDate.now().plusDays(product.getLeadTime());
        return expectedRestockDate.isAfter(product.getSeasonEndDate());
    }

    private boolean isBeforeSeasonStart(Product product) {
        return product.getSeasonStartDate().isAfter(LocalDate.now());
    }

    private boolean isInSeason(Product product, LocalDate date) {
        return date.isAfter(product.getSeasonStartDate())
            && date.isBefore(product.getSeasonEndDate());
    }
}
