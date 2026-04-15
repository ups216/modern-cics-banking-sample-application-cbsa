package com.banking.gateway.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RouteConfig {

    @Bean
    public RouteLocator customRouteLocator(RouteLocatorBuilder builder) {
        return builder.routes()
                .route("account-service", r -> r
                        .path("/api/v1/accounts/**", "/api/v1/bank/**")
                        .uri("http://${ACCOUNT_HOST:localhost}:${ACCOUNT_PORT:8081}"))
                .route("customer-service", r -> r
                        .path("/api/v1/customers/**")
                        .uri("http://${CUSTOMER_HOST:localhost}:${CUSTOMER_PORT:8082}"))
                .route("transaction-service", r -> r
                        .path("/api/v1/transactions/**")
                        .uri("http://${TXN_HOST:localhost}:${TXN_PORT:8083}"))
                .route("batch-service", r -> r
                        .path("/api/v1/batch/**")
                        .uri("http://${BATCH_HOST:localhost}:${BATCH_PORT:8084}"))
                .build();
    }
}
