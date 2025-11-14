package com.nimbleways.springboilerplate.domain.models;

import com.nimbleways.springboilerplate.domain.exceptions.NotEnoughStockException;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDate;


@Getter
@Builder(access = AccessLevel.PUBLIC)
public class Product {
    private Long id;
    private Integer leadTime;
    private Integer available;
    private ProductTypeEnum type;
    private String name;
    private LocalDate expiryDate;
    private LocalDate seasonStartDate;
    private LocalDate seasonEndDate;

    public boolean isInStock() {
        return available != null && available > 0;
    }

    public void decreaseStock(int quantity) {
        validateQuantity(quantity);
        validateSufficientStock(quantity);
        this.available = this.available - quantity;
    }

    public void setOutOfStock() {
        this.available = 0;
    }

    public void setLeadTime(int leadTime) {
        validateLeadTime(leadTime);
        this.leadTime = leadTime;
    }

    private void validateQuantity(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }
    }

    private void validateSufficientStock(int quantity) {
        if (available == null || available < quantity) {
            throw new NotEnoughStockException(
                    "Cannot decrease stock by " + quantity +
                            ", only " + (available != null ? available : 0) + " available"
            );
        }
    }

    private void validateLeadTime(int leadTime) {
        if (leadTime < 0) {
            throw new IllegalArgumentException("Lead time cannot be negative");
        }
    }
}