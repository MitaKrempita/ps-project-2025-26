package raf.ppantic.gateway.filter;

import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.http.server.reactive.ServerHttpResponseDecorator;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.time.Instant;

@Component
public class ResponseHeaderFilter implements GlobalFilter, Ordered {

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        long startTime = Instant.now().toEpochMilli();

        ServerHttpRequest request = exchange.getRequest();

        ServerHttpResponseDecorator decoratedResponse = new ServerHttpResponseDecorator(exchange.getResponse()) {
            @Override
            public Mono<Void> writeWith(org.reactivestreams.Publisher<? extends org.springframework.core.io.buffer.DataBuffer> body) {
                getDelegate().getHeaders().set("X-Processing-Time",
                        (Instant.now().toEpochMilli() - startTime) + "ms");
                getDelegate().getHeaders().set("X-Service-Name", "gateway-service");
                getDelegate().getHeaders().set("X-Service-Status", "healthy");

                String traceId = request.getHeaders().getFirst("X-Trace-Id");
                if (traceId != null) {
                    getDelegate().getHeaders().set("X-Trace-Id", traceId);
                }

                return super.writeWith(body);
            }
        };

        return chain.filter(exchange.mutate().response(decoratedResponse).build());
    }

    @Override
    public int getOrder() {
        return -2;
    }
}
