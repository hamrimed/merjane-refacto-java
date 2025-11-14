package com.nimbleways.springboilerplate.domain.models;

import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@Builder(access = AccessLevel.PUBLIC)
public class Product {
    private Long id;
    private Integer leadTime;
    private Integer available;
    private ProductTypeEnum type;
    private String name;
    private LocalDate expiryDate;
    private LocalDate seasonStartDate;
    private LocalDate seasonEndDate;
}