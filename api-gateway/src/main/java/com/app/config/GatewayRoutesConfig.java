package com.app.config;

import com.app.filters.CustomHeaderFilter;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GatewayRoutesConfig {

    @Bean
    public RouteLocator customRoutes(RouteLocatorBuilder builder) {
        return builder.routes()

                // Example route to user-service (load balanced)
                .route("user-service", r -> r.path("/users/**")
                        //.filters(f -> f.stripPrefix(2))
                        .filters(f -> f.stripPrefix(2)
                                .filter(new CustomHeaderFilter().apply(new CustomHeaderFilter.Config("X-My-Header", "Gateway"))))
                        .uri("lb://USER-SERVICE"))

                // Static route to external API
                .route("httpbin", r -> r.path("/httpbin/**")
                        .filters(f -> f.stripPrefix(1))
                        .uri("https://httpbin.org"))

                .build();
    }
}

