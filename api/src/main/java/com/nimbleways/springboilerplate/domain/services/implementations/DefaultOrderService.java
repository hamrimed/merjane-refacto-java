package com.nimbleways.springboilerplate.domain.services.implementations;

import com.nimbleways.springboilerplate.domain.config.DomainComponent;
import com.nimbleways.springboilerplate.domain.exceptions.OrderNotFoundException;
import com.nimbleways.springboilerplate.domain.exceptions.ProductHandlerNotFoundException;
import com.nimbleways.springboilerplate.domain.handlers.ProductStockHandler;
import com.nimbleways.springboilerplate.domain.api.OrderService;
import com.nimbleways.springboilerplate.domain.models.Order;
import com.nimbleways.springboilerplate.domain.models.Product;
import com.nimbleways.springboilerplate.domain.spi.OrderDao;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.Set;

@AllArgsConstructor
@Slf4j
@DomainComponent
public class DefaultOrderService implements OrderService {
    private final OrderDao orderDao;
    private Set<ProductStockHandler> productHandlers;

    @Override
    public Order processOrder(Long orderId) {
        Order order = getOrderById(orderId);
        log.info("Processing orderEntity with id: {}", orderId);
        Set<Product> products = order.getItems();
        for (Product product : products) {
            ProductStockHandler handler = getHandler(product);
            handler.handle(product);
        }
        return order;
    }

    private Order getOrderById(Long orderId) {
        return orderDao.findById(orderId)
                .orElseThrow(() -> new OrderNotFoundException(orderId));
    }
    private ProductStockHandler getHandler(Product product) {
        return productHandlers.stream()
                .filter(handler -> handler.supports(product))
                .findFirst()
                .orElseThrow(() -> new ProductHandlerNotFoundException(product.getType()));
    }
}