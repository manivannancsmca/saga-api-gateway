package com.api_gateway.exception;

import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Component;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;

import org.springframework.boot.web.reactive.error.ErrorWebExceptionHandler;

import org.springframework.web.server.ServerWebExchange;
import org.springframework.http.server.reactive.ServerHttpResponse;

import org.springframework.cloud.gateway.support.NotFoundException;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;

import org.springframework.core.io.buffer.DataBuffer;

import reactor.core.publisher.Mono;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.net.ConnectException;
import java.util.concurrent.TimeoutException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.time.LocalDateTime;

@Component
@Slf4j
@Order(Ordered.HIGHEST_PRECEDENCE)
public class GatewayExceptionHandler implements ErrorWebExceptionHandler, Ordered {

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public int getOrder() {
        return Ordered.HIGHEST_PRECEDENCE;
    }

    @SuppressWarnings("null")
    @Override
    public Mono<Void> handle(@SuppressWarnings("null") ServerWebExchange exchange,
            @SuppressWarnings("null") Throwable ex) {
        ServerHttpResponse response = exchange.getResponse();
        response.getHeaders().setContentType(MediaType.APPLICATION_JSON);

        String message;
        HttpStatus status;

        if (ex instanceof ConnectException) {
            status = HttpStatus.SERVICE_UNAVAILABLE;
            message = "Service is currently unavailable. Please try again later.";
        } else if (ex instanceof TimeoutException) {
            status = HttpStatus.GATEWAY_TIMEOUT;
            message = "Request timed out. Please try again.";
        } else if (ex instanceof NotFoundException) {
            status = HttpStatus.NOT_FOUND;
            message = "Requested service route not found.";
        } else {
            status = HttpStatus.INTERNAL_SERVER_ERROR;
            message = "An unexpected error occurred at the gateway.";
        }

        response.setStatusCode(status);
        log.error("GATEWAY ERROR - {}: {}", status, ex.getMessage());

        Map<String, Object> errorBody = new LinkedHashMap<>();
        errorBody.put("success", false);
        errorBody.put("status", status.value());
        errorBody.put("message", message);
        errorBody.put("timestamp", LocalDateTime.now().toString());

        try {
            byte[] bytes = objectMapper.writeValueAsBytes(errorBody);
            @SuppressWarnings("null")
            DataBuffer buf = response.bufferFactory().wrap(bytes);
            return response.writeWith(Mono.just(buf));
        } catch (Exception e) {
            return response.setComplete();
        }
    }
}