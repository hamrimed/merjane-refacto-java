package com.nimbleways.springboilerplate.business.handlers.implementations;

import com.nimbleways.springboilerplate.business.services.ProductStockService;
import com.nimbleways.springboilerplate.business.services.implementations.NotificationService;
import com.nimbleways.springboilerplate.entities.Product;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component("seasonalProductStockHandler")
public class SeasonalProductStockHandler extends AbstarctProductStockHandler {

    protected SeasonalProductStockHandler(ProductStockService productStockService, NotificationService notificationService) {
        super(productStockService, notificationService);
    }

    @Override
    public boolean checkAvailability(Product product) {
        return isInSeason(product, LocalDate.now());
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
