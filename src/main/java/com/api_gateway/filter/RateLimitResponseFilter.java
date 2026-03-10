package com.api_gateway.filter;

import lombok.extern.slf4j.Slf4j;
// import org.springframework.cloud.gateway.filter.GatewayFilterChain;
// import org.springframework.cloud.gateway.filter.GlobalFilter;
// import org.springframework.core.Ordered;
// import org.springframework.http.HttpStatus;
// import org.springframework.stereotype.Component;
// import org.springframework.web.server.ServerWebExchange;
// import reactor.core.publisher.Mono;

//@Component
@Slf4j
public class RateLimitResponseFilter { //implements GlobalFilter, Ordered {

    // @Override
    // public Mono<Void> filter(ServerWebExchange exchange,
    //                          GatewayFilterChain chain) {
    //     return chain.filter(exchange).then(Mono.fromRunnable(() -> {

    //         // ✅ Add rate limit info to response headers
    //         var response = exchange.getResponse();
    //         var headers  = response.getHeaders();

    //         String remaining = headers.getFirst("X-RateLimit-Remaining");
    //         String limit     = headers.getFirst("X-RateLimit-Limit");

    //         if (HttpStatus.TOO_MANY_REQUESTS
    //                 .equals(response.getStatusCode())) {

    //             log.warn("RATE LIMIT HIT - path={}, key={}",
    //                     exchange.getRequest().getPath(),
    //                     exchange.getRequest().getHeaders()
    //                             .getFirst("X-User-Id"));

    //             // ✅ Tell client when to retry
    //             headers.set("X-RateLimit-Retry-After", "1s");
    //             headers.set("X-RateLimit-Policy",
    //                     "Token Bucket — upgrade plan for higher limits");
    //         }

    //         if (remaining != null) {
    //             log.debug("Rate limit - remaining={}/{}", remaining, limit);
    //         }
    //     }));
    // }

    // @Override
    // public int getOrder() { return Ordered.LOWEST_PRECEDENCE - 1; }
}
