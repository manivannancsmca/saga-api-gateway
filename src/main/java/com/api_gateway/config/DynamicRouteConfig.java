package com.api_gateway.config;

import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.gateway.filter.factory.SpringCloudCircuitBreakerFilterFactory;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
@Slf4j
public class DynamicRouteConfig {

    // ✅ Register all your microservices here — just add name + path
    private static final List<ServiceDefinition> SERVICES = List.of(
            new ServiceDefinition("product-service", "/api/products/**"),
            new ServiceDefinition("order-service",   "/api/orders/**")
            // ✅ Add as many as you want — config auto-applies to all
    );

    @Bean
    public RouteLocator dynamicRouteLocator(RouteLocatorBuilder builder) {
        RouteLocatorBuilder.Builder routes = builder.routes();

        SERVICES.forEach(service -> {
            log.info("Registering route → {} : {}", service.name(), service.path());

            // ── API Route ─────────────────────────────────────────────
            routes.route(service.name(),
                    r -> r.path(service.path())
                            .filters(f -> f
                                    .stripPrefix(0)
                                    // ✅ Circuit Breaker with fallback — auto wired
                                    .circuitBreaker(config -> config
                                            .setName(service.name() + "-cb")
                                            .setFallbackUri("forward:/fallback/" + service.name())))
                            .uri("lb://" + service.name()));

            // ── Swagger Route ─────────────────────────────────────────
            routes.route(service.name() + "-swagger",
                    r -> r.path("/" + service.name() + "/v3/api-docs/**")
                            .filters(f -> f.stripPrefix(1))
                            .uri("lb://" + service.name()));
        });

        return routes.build();
    }

    // ✅ Simple record to define a service
    public record ServiceDefinition(String name, String path) {}
}