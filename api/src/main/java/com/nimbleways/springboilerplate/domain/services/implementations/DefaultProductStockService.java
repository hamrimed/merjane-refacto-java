package com.nimbleways.springboilerplate.domain.services.implementations;

import com.nimbleways.springboilerplate.domain.config.DomainComponent;
import com.nimbleways.springboilerplate.domain.exceptions.NotEnoughStockException;
import com.nimbleways.springboilerplate.domain.models.Product;
import com.nimbleways.springboilerplate.domain.services.ProductStockService;
import com.nimbleways.springboilerplate.domain.spi.ProductDao;
import lombok.AllArgsConstructor;

import static java.util.Objects.requireNonNull;

@DomainComponent
@AllArgsConstructor
public class DefaultProductStockService implements ProductStockService {
    private final ProductDao productDao;

    @Override
    public boolean isInStock(Product product) {
        validateProduct(product);
        return product.getAvailable() > 0;
    }

    @Override
    public void decreaseStock(Product product, int quantity) {
        validateProduct(product);
        validateQuantity(quantity);
        validateSufficientStock(product, quantity);
        product.setAvailable(product.getAvailable() - quantity);
        productDao.save(product);
    }

    @Override
    public void setOutOfStock(Product product) {
        product.setAvailable(0);
        productDao.save(product);
    }

    @Override
    public void setLeadTime(int leadTime, Product product) {
        validateProduct(product);
        validateLeadTime(leadTime);
        product.setLeadTime(leadTime);
        productDao.save(product);
    }

    private void validateProduct(Product product) {
        requireNonNull(product, "Product cannot be null");
    }

    private void validateQuantity(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }
    }

    private void validateSufficientStock(Product product, int quantity) {
        if (product.getAvailable() < quantity) {
            throw new NotEnoughStockException(
                    "Cannot decrease stock by " + quantity +
                            ", only " + product.getAvailable() + " available"
            );
        }
    }

    private void validateLeadTime(int leadTime) {
        if (leadTime < 0) {
            throw new IllegalArgumentException("Lead time cannot be negative");
        }
    }
}