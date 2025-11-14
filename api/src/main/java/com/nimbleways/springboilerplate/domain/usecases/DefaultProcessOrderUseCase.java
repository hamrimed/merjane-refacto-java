package com.nimbleways.springboilerplate.domain.usecases;

import com.nimbleways.springboilerplate.domain.config.DomainComponent;
import com.nimbleways.springboilerplate.domain.exceptions.OrderNotFoundException;
import com.nimbleways.springboilerplate.domain.exceptions.ProductHandlerNotFoundException;
import com.nimbleways.springboilerplate.domain.services.ProductStockStrategy;
import com.nimbleways.springboilerplate.domain.ports.in.ProcessOrderUseCase;
import com.nimbleways.springboilerplate.domain.models.Order;
import com.nimbleways.springboilerplate.domain.models.Product;
import com.nimbleways.springboilerplate.domain.ports.out.OrderRepositoryPort;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.Set;

@AllArgsConstructor
@Slf4j
@DomainComponent
public class DefaultProcessOrderUseCase implements ProcessOrderUseCase {
    private final OrderRepositoryPort orderRepository;
    private Set<ProductStockStrategy> productHandlers;

    @Override
    public Order processOrder(Long orderId) {
        Order order = getOrderById(orderId);
        log.info("Processing orderEntity with id: {}", orderId);
        Set<Product> products = order.getItems();
        for (Product product : products) {
            getStrategy(product).handle(product);
        }
        return order;
    }

    private Order getOrderById(Long orderId) {
        return orderRepository.findById(orderId)
                .orElseThrow(() -> new OrderNotFoundException(orderId));
    }
    private ProductStockStrategy getStrategy(Product product) {
        return productHandlers.stream()
                .filter(handler -> handler.supports(product))
                .findFirst()
                .orElseThrow(() -> new ProductHandlerNotFoundException(product.getType()));
    }
}