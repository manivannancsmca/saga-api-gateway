package com.api_gateway.config;

import lombok.Getter;

@Getter
public enum ServiceRateLimitProfile {

    //                              replenish  burst  profile reason
    //                              Rate/sec   cap
    HIGH_TRAFFIC    (100,  200),   // Product browsing  — users view frequently
    MEDIUM_TRAFFIC  ( 50,  100),   // User profile      — moderate access
    LOW_TRAFFIC     ( 20,   40),   // Order placement   — rare, intentional
    CRITICAL        (  5,   10),   // Payment           — very strict, sensitive
    INTERNAL        (200,  400);   // Internal/health   — no restriction

    private final int replenishRate;    // tokens added per second
    private final int burstCapacity;    // max tokens bucket can hold

    ServiceRateLimitProfile(int replenishRate, int burstCapacity) {
        this.replenishRate = replenishRate;
        this.burstCapacity = burstCapacity;
    }
}
