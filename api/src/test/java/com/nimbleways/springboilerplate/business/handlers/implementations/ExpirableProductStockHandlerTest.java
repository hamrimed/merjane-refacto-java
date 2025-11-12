package com.nimbleways.springboilerplate.business.handlers.implementations;

import com.nimbleways.springboilerplate.business.services.ProductStockService;
import com.nimbleways.springboilerplate.business.services.implementations.NotificationService;
import com.nimbleways.springboilerplate.entities.Product;
import com.nimbleways.springboilerplate.utils.Annotations.UnitTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@UnitTest
class ExpirableProductStockHandlerTest {
    @Mock
    private NotificationService notificationService;
    @Mock
    private ProductStockService productStockService;
    @InjectMocks
    private ExpirableProductStockHandler expirableProductStockHandler;

    @Test
    void testIsAvailableWhenNotExpired() {
        // GIVEN
        Product product = new Product(null, 0, 10, null, "Milk", null, null, null);
        product.setExpiryDate(LocalDate.now().plusDays(5));
        when(productStockService.isInStock(product)).thenReturn(true);

        // WHEN
        boolean result = expirableProductStockHandler.isAvailable(product);

        // THEN
        assertTrue(result);
    }

    @Test
    void testIsAvailableWhenExpired() {
        // GIVEN
        Product product = new Product(null, 0, 10, null, "Milk", null, null, null);
        product.setExpiryDate(LocalDate.now().minusDays(1));
        when(productStockService.isInStock(product)).thenReturn(true);

        // WHEN
        boolean result = expirableProductStockHandler.isAvailable(product);

        // THEN
        assertFalse(result);
    }

    @Test
    void testHandleNonExpiredProduct() {
        // GIVEN
        Product product = new Product(null, 0, 10, null, "Milk", null, null, null);
        product.setExpiryDate(LocalDate.now().plusDays(5));
        when(productStockService.isInStock(product)).thenReturn(true);

        // WHEN
        expirableProductStockHandler.handle(product);

        // THEN
        verify(productStockService).decreaseStock(product, 1);
    }

    @Test
    void testHandleExpiredProduct() {
        // GIVEN
        Product product = new Product(null, 0, 10, null, "Milk", null, null, null);
        product.setExpiryDate(LocalDate.now().minusDays(1));
        when(productStockService.isInStock(product)).thenReturn(true);

        // WHEN
        expirableProductStockHandler.handle(product);

        // THEN
        verify(notificationService).sendExpirationNotification(product.getName(), product.getExpiryDate());
        verify(productStockService).setOutOfStock(product);
    }
}