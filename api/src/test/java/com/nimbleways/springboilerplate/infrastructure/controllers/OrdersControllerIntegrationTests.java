package com.nimbleways.springboilerplate.infrastructure.controllers;

import com.nimbleways.springboilerplate.infrastructure.adapters.out.persistence.jpa.entities.OrderEntity;
import com.nimbleways.springboilerplate.infrastructure.adapters.out.persistence.jpa.entities.ProductEntity;
import com.nimbleways.springboilerplate.infrastructure.adapters.out.persistence.jpa.entities.ProductType;
import com.nimbleways.springboilerplate.infrastructure.adapters.out.persistence.jpa.repositories.OrderRepository;
import com.nimbleways.springboilerplate.infrastructure.adapters.out.persistence.jpa.repositories.ProductRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

// Specify the controller class you want to test
// This indicates to spring boot to only load UsersController into the context
// Which allows a better performance and needs to do less mocks
@SpringBootTest
@AutoConfigureMockMvc
class OrdersControllerIntegrationTests {
    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private OrderRepository orderRepository;
    @Autowired
    private ProductRepository productRepository;

    @Test
    void processOrderShouldReturn() throws Exception {
            List<ProductEntity> allProducts = createProducts();
            Set<ProductEntity> orderItems = new HashSet<>(allProducts);
            OrderEntity orderEntity = createOrder(orderItems);
            productRepository.saveAll(allProducts);
            orderEntity = orderRepository.save(orderEntity);

            mockMvc.perform(post("/orders/{orderId}/processOrder", orderEntity.getId())
                            .contentType("application/json"))
                            .andExpect(status().isOk());
            OrderEntity resultOrderEntity = orderRepository.findById(orderEntity.getId()).get();
            assertEquals(resultOrderEntity.getId(), orderEntity.getId());
    }

    @Test
    void processOrderShouldReturnNotFoundStatusWhenOrderNotFound() throws Exception {
        Long nonExistentOrderId = 123L;
        mockMvc.perform(post("/orders/{orderId}/processOrder", nonExistentOrderId)
                        .contentType("application/json"))
                        .andExpectAll(
                                status().isNotFound(),
                                jsonPath("$.status").value(404),
                                jsonPath("$.message").value("OrderEntity not found with id: " + nonExistentOrderId)
                        );
    }

    private static OrderEntity createOrder(Set<ProductEntity> products) {
        OrderEntity orderEntity = new OrderEntity();
        orderEntity.setItems(products);
        return orderEntity;
    }

    private static List<ProductEntity> createProducts() {
        List<ProductEntity> products = new ArrayList<>();
        products.add(new ProductEntity(null, 15, 30, ProductType.NORMAL, "USB Cable", null, null, null));
        products.add(new ProductEntity(null, 10, 0, ProductType.NORMAL, "USB Dongle", null, null, null));
        products.add(new ProductEntity(null, 15, 30, ProductType.EXPIRABLE, "Butter", LocalDate.now().plusDays(26), null,
                        null));
        products.add(new ProductEntity(null, 90, 6, ProductType.EXPIRABLE, "Milk", LocalDate.now().minusDays(2), null, null));
        products.add(new ProductEntity(null, 15, 30, ProductType.SEASONAL, "Watermelon", null, LocalDate.now().minusDays(2),
                        LocalDate.now().plusDays(58)));
        products.add(new ProductEntity(null, 15, 30, ProductType.SEASONAL, "Grapes", null, LocalDate.now().plusDays(180),
                        LocalDate.now().plusDays(240)));
        return products;
    }
}
