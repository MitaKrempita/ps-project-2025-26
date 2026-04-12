package raf.ppantic.gateway.filter;

import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.time.Instant;

@Component
public class ResponseHeaderFilter implements GlobalFilter, Ordered {

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        long startTime = Instant.now().toEpochMilli();

        return chain.filter(exchange).then(Mono.fromRunnable(() -> {
            ServerHttpResponse response = exchange.getResponse();
            long duration = Instant.now().toEpochMilli() - startTime;

            response.getHeaders().add("X-Processing-Time", duration + "ms");
            response.getHeaders().add("X-Service-Name", "gateway-service");
            response.getHeaders().add("X-Service-Status", "healthy");

            String traceId = exchange.getRequest().getHeaders().getFirst("X-Trace-Id");
            if (traceId != null) {
                response.getHeaders().add("X-Trace-Id", traceId);
            }
        }));
    }

    @Override
    public int getOrder() {
        return -2;
    }
}
