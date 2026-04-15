package raf.ppantic.gateway.filter;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

@Slf4j
@Component
@RefreshScope
public class RateLimitFilter implements GlobalFilter, Ordered {
    private final Map<String, RequestCount> requestCounts = new ConcurrentHashMap<>();
    @Value("${gateway.rate-limit.requests-per-second:10}")
    private int maxRequestsPerSecond;

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        String clientKey = getClientKey(exchange);
        long currentTime = System.currentTimeMillis();

        RequestCount count = requestCounts.computeIfAbsent(clientKey,
                k -> new RequestCount(currentTime));

        synchronized (count) {
            if (currentTime - count.windowStart > 1000) {
                count.count = 0;
                count.windowStart = currentTime;
            }

            count.increment();

            if (count.count > maxRequestsPerSecond) {
                ServerHttpResponse response = exchange.getResponse();
                response.setStatusCode(HttpStatus.TOO_MANY_REQUESTS);
                response.getHeaders().setContentType(MediaType.APPLICATION_JSON);
                response.getHeaders().add("X-RateLimit-Limit", String.valueOf(maxRequestsPerSecond));
                response.getHeaders().add("X-RateLimit-Remaining", "0");

                String body = "{\"error\":\"429 TOO_MANY_REQUESTS\",\"message\":\"Rate limit exceeded. Please try again later.\"}";
                DataBuffer buffer = response.bufferFactory().wrap(body.getBytes(StandardCharsets.UTF_8));
                return response.writeWith(Mono.just(buffer));
            }

            exchange.getResponse().getHeaders().add("X-RateLimit-Limit", String.valueOf(maxRequestsPerSecond));
            exchange.getResponse().getHeaders().add("X-RateLimit-Remaining",
                    String.valueOf(Math.max(0, maxRequestsPerSecond - count.count)));
        }

        return chain.filter(exchange);
    }

    @Override
    public int getOrder() {
        return 1;
    }

    private String getClientKey(ServerWebExchange exchange) {
        String apiKey = exchange.getRequest().getHeaders().getFirst("X-API-KEY");
        if (apiKey != null && !apiKey.isBlank()) {
            return "api:" + apiKey;
        }
        if (exchange.getRequest().getRemoteAddress() == null) {
            return "ip:unknown";
        }
        return "ip:" + Objects.requireNonNull(exchange.getRequest().getRemoteAddress()).getAddress().getHostAddress();
    }

    private static class RequestCount {
        private long windowStart;
        private int count;

        public RequestCount(long windowStart) {
            this.windowStart = windowStart;
            this.count = 0;
        }

        public void increment() {
            this.count++;
        }
    }
}
