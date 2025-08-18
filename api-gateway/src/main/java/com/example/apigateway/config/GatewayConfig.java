package com.example.apigateway.config;

import com.example.apigateway.filter.JwtAuthenticationFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GatewayConfig {

   
    @Bean
    public RouteLocator gatewayRoutes(RouteLocatorBuilder builder) {
        return builder.routes()
                .route("employee-service", r -> r.path("/employees/**")
                       // .filters(f -> f.filter(jwtAuthFilter))
                        .uri("lb://employee-service"))
                .route("address-service", r -> r.path("/address/**")
                        //.filters(f -> f.filter(jwtAuthFilter))
                        .uri("lb://address-service"))
                .build();
    }
}
