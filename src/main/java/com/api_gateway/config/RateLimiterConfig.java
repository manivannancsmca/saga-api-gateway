package com.api_gateway.config;

import lombok.extern.slf4j.Slf4j;
// import org.springframework.cloud.gateway.filter.ratelimit.KeyResolver;
// import org.springframework.context.annotation.Bean;
// import org.springframework.context.annotation.Configuration;
// import reactor.core.publisher.Mono;

//@Configuration
@Slf4j
public class RateLimiterConfig {

    // ✅ Rate limit by USER ID if authenticated, fallback to IP
    // @Bean
    // public KeyResolver keyResolver() {
    //     return exchange -> {
    //         // Check JWT token header first
    //         String userId = exchange.getRequest()
    //                 .getHeaders()
    //                 .getFirst("X-User-Id");    // Set by auth service

    //         if (userId != null && !userId.isBlank()) {
    //             log.debug("Rate limit key - USER: {}", userId);
    //             return Mono.just("user:" + userId);   // Per user limit
    //         }

    //         // Fallback to IP address
    //         return Mono.justOrEmpty(
    //                 exchange.getRequest().getRemoteAddress())
    //                 .map(addr -> {
    //                     String ip = addr.getAddress().getHostAddress();
    //                     log.debug("Rate limit key - IP: {}", ip);
    //                     return "ip:" + ip;            // Per IP limit
    //                 })
    //                 .defaultIfEmpty("ip:unknown");
    //     };
    // }
}
