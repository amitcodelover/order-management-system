package com.techdevsimplified.gateway;

import com.techdevsimplified.gateway.filter.AuthenticationFilter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GatewayConfig {

    private static final Logger log = LoggerFactory.getLogger(GatewayConfig.class);

    @Autowired
    private AuthenticationFilter authenticationFilter;

    @Value("${item.service.url}")
    private String itemServiceUrl;

    @Value("${order.service.url}")
    private String orderServiceUrl;

    @Value("${item-availability.service.url}")
    private String itemAvailabilityServiceUrl;

    @Bean
    public RouteLocator routes(RouteLocatorBuilder builder) {
        log.info("Creating routes");
        return builder.routes()
                .route("item-service", r -> r.path("/api/item/**")
                        .filters(f -> f.filter(authenticationFilter.apply(new AuthenticationFilter.Config())))
                        .uri(itemServiceUrl))
                .route("order-service", r -> r.path("/api/order/**")
                        .filters(f -> f.filter(authenticationFilter.apply(new AuthenticationFilter.Config())))
                        .uri(orderServiceUrl))
                .route("item-availability-service", r -> r.path("/api/inventory/**")
                        .filters(f -> f.filter(authenticationFilter.apply(new AuthenticationFilter.Config())))
                        .uri(itemAvailabilityServiceUrl))
                .build();
    }
}
