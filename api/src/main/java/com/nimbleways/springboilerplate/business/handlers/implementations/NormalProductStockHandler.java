package com.nimbleways.springboilerplate.business.handlers.implementations;

import com.nimbleways.springboilerplate.business.services.ProductStockService;
import com.nimbleways.springboilerplate.business.services.implementations.NotificationService;
import com.nimbleways.springboilerplate.entities.Product;
import org.springframework.stereotype.Component;

@Component("normalProductStockHandler")
public class NormalProductStockHandler extends AbstarctProductStockHandler {

    protected NormalProductStockHandler(ProductStockService productStockService, NotificationService notificationService) {
        super(productStockService, notificationService);
    }

    /**
     * Currently this method returns always {@code true}, meaning there are
     * no additional business rules that restrict product availability
     * beyond the basic stock check performed in {@link #isAvailable(Product)}.
     */
    @Override
    protected boolean checkAvailability(Product product) {
        return true;
    }

    @Override
    public void handleUnavailable(Product product) {
        int leadTime = product.getLeadTime();
        if (leadTime > 0) {
            recordLeadTimeAndNotifyDelay(leadTime, product);
        }
    }
}
