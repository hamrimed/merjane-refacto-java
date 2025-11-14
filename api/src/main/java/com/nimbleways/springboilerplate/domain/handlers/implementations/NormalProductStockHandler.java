package com.nimbleways.springboilerplate.domain.handlers.implementations;

import com.nimbleways.springboilerplate.domain.config.DomainComponent;
import com.nimbleways.springboilerplate.domain.models.Product;
import com.nimbleways.springboilerplate.domain.models.ProductTypeEnum;
import com.nimbleways.springboilerplate.domain.services.ProductStockService;
import com.nimbleways.springboilerplate.domain.services.implementations.NotificationService;

@DomainComponent
public class NormalProductStockHandler extends AbstarctProductStockHandler {

    public NormalProductStockHandler(ProductStockService productStockService, NotificationService notificationService) {
        super(productStockService, notificationService);
    }

    @Override
    public boolean supports(Product product) {
        return product.getType() == ProductTypeEnum.NORMAL;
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
