package com.nimbleways.springboilerplate.business.services.implementations;

import com.nimbleways.springboilerplate.business.exceptions.OrderNotFoundException;
import com.nimbleways.springboilerplate.business.exceptions.ProductHandlerNotFoundException;
import com.nimbleways.springboilerplate.business.handlers.ProductStockHandler;
import com.nimbleways.springboilerplate.entities.Order;
import com.nimbleways.springboilerplate.entities.Product;
import com.nimbleways.springboilerplate.entities.ProductType;
import com.nimbleways.springboilerplate.persistence.OrderRepository;
import com.nimbleways.springboilerplate.utils.Annotations.UnitTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Map;
import java.util.Optional;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@UnitTest
class DefaultOrderServiceTest {

    @Mock
    private OrderRepository orderRepository;
    @Mock
    private ProductStockHandler productStockHandler;
    @Mock
    private Map<ProductType, ProductStockHandler> productHandlers;
    @InjectMocks
    private DefaultOrderService orderService;

    @Test
    void testProcessOrderWithoutProducts() {
        // GIVEN
        Order order = createOrder(123L, Set.of());
        when(orderRepository.findById(order.getId())).thenReturn(Optional.of(order));

        // WHEN
        Order result = orderService.processOrder(order.getId());

        // THEN
        assertThat(result).isEqualTo(order);
        verify(orderRepository).findById(order.getId());
        verify(productHandlers, never()).get(any());
        verify(productStockHandler, never()).handle(any());
    }

    @Test
    void testProcessOrderWithProducts() {
        // GIVEN
        Product product = new Product(null, 0, 10, ProductType.NORMAL, "RJ45 Cable", null, null, null);
        Order order = createOrder(123L, Set.of(product));
        when(orderRepository.findById(order.getId())).thenReturn(Optional.of(order));
        when(productHandlers.get(ProductType.NORMAL)).thenReturn(productStockHandler);

        // WHEN
        Order result = orderService.processOrder(order.getId());
        // THEN
        assertThat(result).isEqualTo(order);
        verify(orderRepository).findById(order.getId());
        verify(productHandlers).get(ProductType.NORMAL);
        verify(productStockHandler).handle(product);
    }

    @Test
    void testProcessOrderWithMultipleProducts() {
        // GIVEN
        Product product1 = new Product(null, 0, 10, ProductType.NORMAL, "RJ45 Cable", null, null, null);
        Product product2 = new Product(null, 5, 0, ProductType.NORMAL, "USB Dongle", null, null, null);
        Order order = createOrder(123L, Set.of(product1, product2));
        when(orderRepository.findById(order.getId())).thenReturn(Optional.of(order));
        when(productHandlers.get(ProductType.NORMAL)).thenReturn(productStockHandler);

        // WHEN
        Order result = orderService.processOrder(order.getId());

        // THEN
        assertThat(result).isEqualTo(order);
        verify(orderRepository).findById(order.getId());
        verify(productHandlers, times(2)).get(ProductType.NORMAL);
        verify(productStockHandler).handle(product1);
        verify(productStockHandler).handle(product2);
    }

    @Test
    void testProcessOrderWithNonExistentOrder() {
        // GIVEN
        Long orderId = 999L;
        when(orderRepository.findById(orderId)).thenReturn(Optional.empty());

        // WHEN / THEN
        assertThatThrownBy(() -> orderService.processOrder(orderId))
                .isInstanceOf(OrderNotFoundException.class)
                .hasMessageContaining("Order not found with id: " + orderId);
        verify(orderRepository).findById(orderId);
        verify(productHandlers, never()).get(any());
        verify(productStockHandler, never()).handle(any());
    }

    @Test
    void testProcessOrderWithUnknownProductType() {
        // GIVEN
        Long orderId = 12345L;
        Product product = new Product(null, 0, 10, ProductType.NORMAL, "RJ45 Cable", null, null, null);
        Order order = createOrder(orderId, Set.of(product));
        when(orderRepository.findById(order.getId())).thenReturn(Optional.of(order));
        when(productHandlers.get(ProductType.NORMAL)).thenReturn(null);

        // WHEN / THEN
        assertThatThrownBy(() -> orderService.processOrder(orderId))
                .isInstanceOf(ProductHandlerNotFoundException.class)
                .hasMessageContaining("No product handler found for the product type: " + ProductType.NORMAL);
        verify(orderRepository).findById(order.getId());
        verify(productHandlers).get(ProductType.NORMAL);
        verify(productStockHandler, never()).handle(any());
    }

    private static Order createOrder(Long id, Set<Product> products) {
        Order order = new Order();
        order.setId(id);
        order.setItems(products);
        return order;
    }
}