package com.nimbleways.springboilerplate.domain.services.implementations;

import com.nimbleways.springboilerplate.domain.config.DomainComponent;
import com.nimbleways.springboilerplate.domain.models.Product;
import com.nimbleways.springboilerplate.domain.models.ProductTypeEnum;
import com.nimbleways.springboilerplate.domain.ports.out.ProductRepositoryPort;
import com.nimbleways.springboilerplate.domain.services.NotificationService;

@DomainComponent
public class NormalProductStockStrategy extends AbstarctProductStockStrategy {
    public NormalProductStockStrategy(ProductRepositoryPort productRepository, NotificationService notificationService) {
        super(productRepository, notificationService);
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
