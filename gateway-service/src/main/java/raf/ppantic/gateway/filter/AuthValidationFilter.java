package raf.ppantic.gateway.filter;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.awt.*;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
public class AuthValidationFilter implements GlobalFilter, Ordered {
    private final WebClient.Builder webClientBuilder;

    private static final String AUTH_SERVICE_URL = "http://localhost:8087";
    private static final String API_KEY_HEADER = "X-API-KEY";

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        ServerHttpRequest request = exchange.getRequest();
        String path = request.getURI().getPath();

        if (path.startsWith("/auth/")) {
            return chain.filter(exchange);
        }

        String apiKey = request.getHeaders().getFirst(API_KEY_HEADER);

        if (apiKey == null || apiKey.isBlank()) {
            return onError(exchange, HttpStatus.UNAUTHORIZED, "Missing X-API-KEY header");
        }

        return webClientBuilder.build()
                .get()
                .uri(AUTH_SERVICE_URL + "/auth/validate-key")
                .header(API_KEY_HEADER, apiKey)
                .retrieve()
                .bodyToMono(AuthValidationResponse.class)
                .flatMap(response -> {
                    if (response.valid()) {
                        ServerHttpRequest modifiedRequest = request.mutate()
                                .header("X-Authenticated-User", response.username)
                                .header("X-User-Role", String.join(",", response.roles()))
                                .build();
                        log.debug("Authenticated user: {}, roles: {}", response.username(), response.roles());
                        return chain.filter(exchange.mutate().request(modifiedRequest).build());
                    } else {
                        return onError(exchange, HttpStatus.SERVICE_UNAVAILABLE, "Auth service unavailable");
                    }
                });
    }

    private Mono<Void> onError(ServerWebExchange exchange, HttpStatus status, String message) {
        ServerHttpResponse response = exchange.getResponse();
        response.setStatusCode(status);
        response.getHeaders().setContentType(MediaType.APPLICATION_JSON);

        String body = String.format("{\"error\":\"%s\",\"message\":\"%s\"}", status, message);
        DataBuffer buffer = response.bufferFactory().wrap(body.getBytes(StandardCharsets.UTF_8));
        return response.writeWith(Mono.just(buffer));
    }

    @Override
    public int getOrder() {
        return -1;
    }

    public record AuthValidationResponse(boolean valid, String username, Long userId, List<String> roles) {}
}
