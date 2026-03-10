package com.api_gateway.component;


import io.github.resilience4j.circuitbreaker.CircuitBreakerRegistry;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@Slf4j
@RequiredArgsConstructor
public class CircuitBreakerEventListener {

    private final CircuitBreakerRegistry circuitBreakerRegistry;

    @PostConstruct
    public void registerEventListeners() {
        //  Automatically attaches to ALL circuit breakers — no hardcoding
        circuitBreakerRegistry.getAllCircuitBreakers()
                .forEach(cb -> {
                    log.info("Registering CB events for - {}", cb.getName());
                    cb.getEventPublisher()

                        .onStateTransition(event -> log.warn(
                                "══════════════════════════════════\n" +
                                "CB [{}] {} → {}\n" +
                                "══════════════════════════════════",
                                cb.getName(),
                                event.getStateTransition().getFromState(),
                                event.getStateTransition().getToState()))

                        .onFailureRateExceeded(event -> log.error(
                                "CB [{}] Failure rate: {}%",
                                cb.getName(), event.getFailureRate()))

                        .onCallNotPermitted(event -> log.warn(
                                "CB [{}] OPEN — call blocked",
                                cb.getName()))

                        .onSuccess(event -> log.debug(
                                "CB [{}]  Success in {}ms",
                                cb.getName(), event.getElapsedDuration().toMillis()));
                });
    }
}