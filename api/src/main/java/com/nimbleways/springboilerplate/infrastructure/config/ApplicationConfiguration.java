package com.nimbleways.springboilerplate.infrastructure.config;

import com.nimbleways.springboilerplate.domain.config.DomainComponent;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.FilterType;

@Configuration
@ComponentScan(
        basePackages = "com.nimbleways.springboilerplate",
        includeFilters = @ComponentScan.Filter(type = FilterType.ANNOTATION, classes = DomainComponent.class)
)
public class ApplicationConfiguration {
}
