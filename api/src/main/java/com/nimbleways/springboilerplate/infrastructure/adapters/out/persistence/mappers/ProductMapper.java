package com.nimbleways.springboilerplate.infrastructure.adapters.out.persistence.mappers;

import com.nimbleways.springboilerplate.domain.models.Product;
import com.nimbleways.springboilerplate.domain.models.ProductTypeEnum;
import com.nimbleways.springboilerplate.infrastructure.adapters.out.persistence.jpa.entities.ProductEntity;
import com.nimbleways.springboilerplate.infrastructure.adapters.out.persistence.jpa.entities.ProductType;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {
    public Product toModel(ProductEntity entity) {
        return Product.builder()
                .name(entity.getName())
                .leadTime(entity.getLeadTime())
                .type(toModel(entity.getType()))
                .available(entity.getAvailable())
                .expiryDate(entity.getExpiryDate())
                .seasonStartDate(entity.getSeasonStartDate())
                .seasonEndDate(entity.getSeasonEndDate())
                .build();
    }

    public ProductTypeEnum toModel(ProductType type) {
        return ProductTypeEnum.valueOf(type.name());
    }

    public ProductEntity toEntity(Product product) {
        ProductEntity entity = new ProductEntity();
        entity.setName(product.getName());
        entity.setLeadTime(product.getLeadTime());
        entity.setType(toEntity(product.getType()));
        entity.setAvailable(product.getAvailable());
        entity.setExpiryDate(product.getExpiryDate());
        entity.setSeasonStartDate(product.getSeasonStartDate());
        entity.setSeasonEndDate(product.getSeasonEndDate());
        return entity;
    }

    public ProductType toEntity(ProductTypeEnum type) {
        return ProductType.valueOf(type.name());
    }
}
