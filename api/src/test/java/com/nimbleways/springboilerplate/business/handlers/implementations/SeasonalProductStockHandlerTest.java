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
import static org.mockito.Mockito.anyInt;
import static org.mockito.Mockito.eq;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@UnitTest
class SeasonalProductStockHandlerTest {

    @Mock
    private NotificationService notificationService;
    @Mock
    private ProductStockService productStockService;
    @InjectMocks
    private SeasonalProductStockHandler seasonalProductStockHandler;

    @Test
    void testIsAvailableWhenInSeasonProduct() {
        // GIVEN
        Product product = new Product(null, 0, 10, null, "Winter Jacket", null, null, null);
        product.setSeasonStartDate(LocalDate.now().minusDays(10));
        product.setSeasonEndDate(LocalDate.now().plusDays(10));
        when(productStockService.isInStock(product)).thenReturn(true);
        // WHEN
        boolean isAvailable = seasonalProductStockHandler.isAvailable(product);
        // THEN
        assertTrue(isAvailable);
    }

    @Test
    void testIsAvailableWhenOutSeasonProduct() {
        // GIVEN
        Product product = new Product(null, 0, 10, null, "Winter Jacket", null, null, null);
        product.setSeasonStartDate(LocalDate.now().plusDays(10));
        product.setSeasonEndDate(LocalDate.now().plusDays(20));
        when(productStockService.isInStock(product)).thenReturn(true);
        // WHEN
        boolean isAvailable = seasonalProductStockHandler.isAvailable(product);
        // THEN
        assertFalse(isAvailable);
    }

    @Test
    void testHandleInSeasonProduct() {
        // GIVEN
        Product product = new Product(null, 0, 10, null, "Winter Jacket", null, null, null);
        product.setSeasonStartDate(LocalDate.now().minusDays(10));
        product.setSeasonEndDate(LocalDate.now().plusDays(10));
        when(productStockService.isInStock(product)).thenReturn(true);
        // WHEN
        seasonalProductStockHandler.handle(product);
        // THEN
        verify(productStockService).decreaseStock(product, 1);
    }

    @Test
    void testHandleOutOfSeasonProduct() {
        // GIVEN
        Product product = new Product(null, 0, 10, null, "Winter Jacket", null, null, null);
        product.setSeasonStartDate(LocalDate.now().plusDays(5));
        product.setSeasonEndDate(LocalDate.now().plusDays(15));
        when(productStockService.isInStock(product)).thenReturn(true);
        // WHEN
        seasonalProductStockHandler.handle(product);
        // THEN
        verify(notificationService).sendOutOfStockNotification(product.getName());
        verify(productStockService, never()).decreaseStock(eq(product), anyInt());
    }

    @Test
    void testHandleWhenOutOfStockForTheRestOfTheSeason() {
        // GIVEN
        Product product = new Product(null, 0, 10, null, "Winter Jacket", null, null, null);
        product.setSeasonStartDate(LocalDate.now().plusDays(5));
        product.setSeasonEndDate(LocalDate.now().plusDays(10));
        product.setLeadTime(20);
        when(productStockService.isInStock(product)).thenReturn(true);
        // WHEN
        seasonalProductStockHandler.handle(product);
        // THEN
        verify(notificationService, times(1)).sendOutOfStockNotification(product.getName());
        verify(productStockService, times(1)).setOutOfStock(product);
    }

    @Test
    void testHandleWhenOutOfStockButAvailableBeforeSeasonEnds() {
        // GIVEN
        Product product = new Product(null, 0, 10, null, "Winter Jacket", null, null, null);
        product.setSeasonStartDate(LocalDate.now().plusDays(5));
        product.setSeasonEndDate(LocalDate.now().plusDays(15));
        product.setLeadTime(5);
        when(productStockService.isInStock(product)).thenReturn(true);
        // WHEN
        seasonalProductStockHandler.handle(product);
        // THEN
        verify(notificationService, times(1)).sendOutOfStockNotification(product.getName());
        verify(productStockService, never()).setOutOfStock(product);
    }

    @Test
    void testHandleWhenRestockDuringSeason() {
        // GIVEN
        Product product = new Product(null, 0, 10, null, "Winter Jacket", null, null, null);
        product.setSeasonStartDate(LocalDate.now().minusDays(5));
        product.setSeasonEndDate(LocalDate.now().plusDays(5));
        product.setLeadTime(3);
        when(productStockService.isInStock(product)).thenReturn(false);
        // WHEN
        seasonalProductStockHandler.handle(product);
        // THEN
        verify(productStockService).setLeadTime(3, product);
    }
}
