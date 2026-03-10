package com.api_gateway.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

@RestController
@Slf4j
public class FallbackController {

    // ONE endpoint handles fallback for ALL services dynamically
    @RequestMapping("/fallback/{serviceName}")
    public Mono<ResponseEntity<Map<String, Object>>> fallback(
            @PathVariable String serviceName,
            ServerWebExchange exchange) {

        log.warn("CIRCUIT BREAKER FALLBACK triggered for service - {}", serviceName);

        Map<String, Object> response = new LinkedHashMap<>();
        response.put("success",   false);
        response.put("service",   serviceName);
        response.put("status",    HttpStatus.SERVICE_UNAVAILABLE.value());
        response.put("message",   formatServiceName(serviceName)
                + " is currently unavailable. Please try again later.");
        response.put("path",      exchange.getRequest().getPath().toString());
        response.put("timestamp", LocalDateTime.now().toString());

        return Mono.just(ResponseEntity
                .status(HttpStatus.SERVICE_UNAVAILABLE)
                .body(response));
    }

    // Converts "product-service" - "Product Service"
    private String formatServiceName(String serviceName) {
        return java.util.Arrays.stream(serviceName.split("-"))
                .map(word -> Character.toUpperCase(word.charAt(0)) + word.substring(1))
                .reduce((a, b) -> a + " " + b)
                .orElse(serviceName);
    }
}
