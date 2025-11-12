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

import static org.mockito.Mockito.anyInt;
import static org.mockito.Mockito.eq;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@UnitTest
class NormalProductStockHandlerTest {
    @Mock
    private ProductStockService productStockService;
    @Mock
    private NotificationService notificationService;
    @InjectMocks
    private NormalProductStockHandler normalProductStockHandler;

    @Test
    void testHandleAvailableProduct() {
        // GIVEN
        Product product = new Product(null, 0, 10, null, "RJ45 Cable", null, null, null);
        when(productStockService.isInStock(product)).thenReturn(true);
        // WHEN
        normalProductStockHandler.handle(product);
        // THEN
        verify(productStockService).decreaseStock(product, 1);
    }

    @Test
    void testHandleUnavailableProductWithLeadTime() {
        // GIVEN
        Product product = new Product(null, 5, 0, null, "RJ45 Cable", null, null, null);
        when(productStockService.isInStock(product)).thenReturn(false);
        // WHEN
        normalProductStockHandler.handle(product);
        // THEN
        verify(productStockService).setLeadTime(5, product);
    }

    @Test
    void testHandleUnavailableProductWithoutLeadTime() {
        // GIVEN
        Product product = new Product(null, 0, 0, null, "RJ45 Cable", null, null, null);
        when(productStockService.isInStock(product)).thenReturn(false);
        // WHEN
        normalProductStockHandler.handle(product);
        // THEN
        verify(productStockService, never()).setLeadTime(anyInt(), eq(product));
    }
}