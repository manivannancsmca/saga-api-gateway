package com.api_gateway.config;

public record ServiceDefinition(
        String name,                        // Eureka service name
        String path,                        // API path pattern
        ServiceRateLimitProfile profile     // Rate limit profile
) {}
