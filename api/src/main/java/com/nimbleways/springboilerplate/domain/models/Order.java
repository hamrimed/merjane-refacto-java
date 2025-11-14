package com.nimbleways.springboilerplate.domain.models;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Getter
@Setter
@Builder
public class Order {
    private Long id;
    private Set<Product> items;
}