package com.nimbleways.springboilerplate.business.services.implementations;

import com.nimbleways.springboilerplate.business.exceptions.OrderNotFoundException;
import com.nimbleways.springboilerplate.business.exceptions.ProductHandlerNotFoundException;
import com.nimbleways.springboilerplate.business.handlers.ProductStockHandler;
import com.nimbleways.springboilerplate.business.services.OrderService;
import com.nimbleways.springboilerplate.entities.Order;
import com.nimbleways.springboilerplate.entities.Product;
import com.nimbleways.springboilerplate.entities.ProductType;
import com.nimbleways.springboilerplate.persistence.OrderRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;
import java.util.Set;

@Service
public class DefaultOrderService implements OrderService {
    private static final Logger LOG = LoggerFactory.getLogger(DefaultOrderService.class);
    private final OrderRepository orderRepository;
    private final Map<ProductType, ProductStockHandler> productHandlers;

    public DefaultOrderService(OrderRepository orderRepository,
                               Map<ProductType, ProductStockHandler> productHandlers) {
        this.orderRepository = orderRepository;
        this.productHandlers = productHandlers;
    }

    @Override
    @Transactional
    public Order processOrder(Long orderId) {
        Order order = getOrderById(orderId);
        LOG.info("Processing order with id: {}", orderId);
        Set<Product> products = order.getItems();
        products.forEach(this::processProduct);
        return order;
    }

    private Order getOrderById(Long orderId) {
        return orderRepository.findById(orderId)
                .orElseThrow(() -> new OrderNotFoundException(orderId));
    }

    private void processProduct(Product product) {
        getHandler(product.getType()).handle(product);
    }

    private ProductStockHandler getHandler(ProductType productType) {
        ProductStockHandler handler = productHandlers.get(productType);
        if (handler == null) {
            throw new ProductHandlerNotFoundException(productType);
        }
        return handler;
    }
}