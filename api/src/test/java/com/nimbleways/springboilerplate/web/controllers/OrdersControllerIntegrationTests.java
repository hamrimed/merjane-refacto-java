package com.nimbleways.springboilerplate.web.controllers;

import com.nimbleways.springboilerplate.entities.Order;
import com.nimbleways.springboilerplate.entities.Product;
import com.nimbleways.springboilerplate.entities.ProductType;
import com.nimbleways.springboilerplate.persistence.OrderRepository;
import com.nimbleways.springboilerplate.persistence.ProductRepository;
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
            List<Product> allProducts = createProducts();
            Set<Product> orderItems = new HashSet<>(allProducts);
            Order order = createOrder(orderItems);
            productRepository.saveAll(allProducts);
            order = orderRepository.save(order);

            mockMvc.perform(post("/orders/{orderId}/processOrder", order.getId())
                            .contentType("application/json"))
                            .andExpect(status().isOk());
            Order resultOrder = orderRepository.findById(order.getId()).get();
            assertEquals(resultOrder.getId(), order.getId());
    }

    @Test
    void processOrderShouldReturnNotFoundStatusWhenOrderNotFound() throws Exception {
        Long nonExistentOrderId = 123L;
        mockMvc.perform(post("/orders/{orderId}/processOrder", nonExistentOrderId)
                        .contentType("application/json"))
                        .andExpectAll(
                                status().isNotFound(),
                                jsonPath("$.status").value(404),
                                jsonPath("$.message").value("Order not found with id: " + nonExistentOrderId)
                        );
    }

    private static Order createOrder(Set<Product> products) {
        Order order = new Order();
        order.setItems(products);
        return order;
    }

    private static List<Product> createProducts() {
        List<Product> products = new ArrayList<>();
        products.add(new Product(null, 15, 30, ProductType.NORMAL, "USB Cable", null, null, null));
        products.add(new Product(null, 10, 0, ProductType.NORMAL, "USB Dongle", null, null, null));
        products.add(new Product(null, 15, 30, ProductType.EXPIRABLE, "Butter", LocalDate.now().plusDays(26), null,
                        null));
        products.add(new Product(null, 90, 6, ProductType.EXPIRABLE, "Milk", LocalDate.now().minusDays(2), null, null));
        products.add(new Product(null, 15, 30, ProductType.SEASONAL, "Watermelon", null, LocalDate.now().minusDays(2),
                        LocalDate.now().plusDays(58)));
        products.add(new Product(null, 15, 30, ProductType.SEASONAL, "Grapes", null, LocalDate.now().plusDays(180),
                        LocalDate.now().plusDays(240)));
        return products;
    }
}
