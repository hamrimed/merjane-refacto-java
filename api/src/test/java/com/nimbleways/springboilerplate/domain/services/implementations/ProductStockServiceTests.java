package com.nimbleways.springboilerplate.domain.services.implementations;

import com.nimbleways.springboilerplate.domain.exceptions.NotEnoughStockException;
import com.nimbleways.springboilerplate.entities.Product;
import com.nimbleways.springboilerplate.infrastructure.persistence.entities.ProductType;
import com.nimbleways.springboilerplate.infrastructure.persistence.JpaProductDao;
import com.nimbleways.springboilerplate.utils.Annotations.UnitTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;


@ExtendWith(MockitoExtension.class)
@UnitTest
class ProductStockServiceTests {

    @Mock
    private JpaProductDao productRepository;
    @InjectMocks 
    private DefaultProductStockService productStockService;

    @Test
    void testIsInStockWhenProductIsAvailable() {
        // GIVEN
        Product product = new Product(null, 0, 10, ProductType.NORMAL, "RJ45 Cable", null, null, null);

        // WHEN
        boolean inStock = productStockService.isInStock(product);

        // THEN
        assertTrue(inStock);
    }

    @Test
    void testIsInStockWhenProductIsNotAvailable() {
        // GIVEN
        Product product = new Product(null, 0, 0, ProductType.NORMAL, "RJ45 Cable", null, null, null);

        // WHEN
        boolean inStock = productStockService.isInStock(product);

        // THEN
        assertFalse(inStock);
    }
    @Test
    void testDecreaseStockWhenEnoughStock() {
        // GIVEN
        Product product = new Product(null, 0, 10, ProductType.NORMAL, "RJ45 Cable", null, null, null);
        int quantityToReduce = 4;

        when(productRepository.save(product)).thenReturn(product);

        // WHEN
        productStockService.decreaseStock(product, quantityToReduce);

        // THEN
        assertEquals(6, product.getAvailable());
        verify(productRepository, times(1)).save(product);
    }

    @Test
    void testDecreaseStockThrowsWhenNotEnough() {
        // GIVEN
        Product product = new Product(null, 0, 3, ProductType.NORMAL, "RJ45 Cable", null, null, null);
        int quantityToReduce = 5;

        // WHEN /+ THEN
        assertThrows(
                NotEnoughStockException.class,
                () -> productStockService.decreaseStock(product, quantityToReduce)
        );
        verify(productRepository, times(0)).save(product);
        assertEquals(3, product.getAvailable());
    }

    @Test
    void testSetLeadTime() {
        // GIVEN
        Product product = new Product(null, 15, 0, ProductType.NORMAL, "RJ45 Cable", null, null, null);

        when(productRepository.save(product)).thenReturn(product);

        // WHEN
        productStockService.setLeadTime(product.getLeadTime(), product);

        // THEN
        assertEquals(0, product.getAvailable());
        assertEquals(15, product.getLeadTime());
        verify(productRepository, times(1)).save(product);
    }
}