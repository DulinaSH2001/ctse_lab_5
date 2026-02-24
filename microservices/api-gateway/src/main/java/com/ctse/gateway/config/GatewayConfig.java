package com.ctse.gateway.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GatewayConfig {

    @Bean
    public RouteLocator customRouteLocator(RouteLocatorBuilder builder) {
        return builder.routes()
                // Route to Item Service
                .route("item-service", r -> r
                        .path("/items/**")
                        .uri("http://localhost:8081"))
                // Route to Order Service
                .route("order-service", r -> r
                        .path("/orders/**")
                        .uri("http://localhost:8082"))
                // Route to Payment Service
                .route("payment-service", r -> r
                        .path("/payments/**")
                        .uri("http://localhost:8083"))
                .build();
    }
}
