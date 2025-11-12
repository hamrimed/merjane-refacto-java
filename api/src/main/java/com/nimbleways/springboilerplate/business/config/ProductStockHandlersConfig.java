package com.nimbleways.springboilerplate.business.config;

import com.nimbleways.springboilerplate.business.handlers.ProductStockHandler;
import com.nimbleways.springboilerplate.entities.ProductType;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Map;

@Configuration
public class ProductStockHandlersConfig {

    @Bean
    public Map<ProductType, ProductStockHandler> orderProductHandlerMap(
            ProductStockHandler normalProductStockHandler,
            ProductStockHandler seasonalProductStockHandler,
            ProductStockHandler expirableProductStockHandler
    ) {
        return Map.of(
                ProductType.NORMAL, normalProductStockHandler,
                ProductType.SEASONAL, seasonalProductStockHandler,
                ProductType.EXPIRABLE, expirableProductStockHandler
        );
    }
}
