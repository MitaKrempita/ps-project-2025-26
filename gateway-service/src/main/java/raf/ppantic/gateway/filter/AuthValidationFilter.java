package raf.ppantic.gateway.filter;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientRequestException;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import org.springframework.web.reactive.function.client.WebClient.RequestHeadersSpec;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.nio.charset.StandardCharsets;
import java.util.List;

@Component
@RefreshScope
public class AuthValidationFilter implements GlobalFilter, Ordered {
    private final WebClient.Builder webClientBuilder;
    @Value("${gateway.auth-service-url:http://localhost:8087}")
    private String authServiceUrl;

    private static final String API_KEY_HEADER = "X-API-KEY";
    private static final String TRACE_ID_HEADER = "X-Trace-Id";

    public AuthValidationFilter(WebClient.Builder webClientBuilder) {
        this.webClientBuilder = webClientBuilder;
    }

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

        RequestHeadersSpec<?> requestSpec = webClientBuilder.build()
                .get()
                .uri(authServiceUrl + "/auth/validate-key")
                .header(API_KEY_HEADER, apiKey);

        String traceId = request.getHeaders().getFirst(TRACE_ID_HEADER);
        if (traceId != null && !traceId.isBlank()) {
            requestSpec = requestSpec.header(TRACE_ID_HEADER, traceId);
        }

        return requestSpec.retrieve()
                .bodyToMono(AuthValidationResponse.class)
                .flatMap(response -> {
                    if (response.valid()) {
                        List<String> roles = response.roles() == null ? List.of() : response.roles();
                        String username = response.username() == null ? "unknown" : response.username();
                        ServerHttpRequest modifiedRequest = request.mutate()
                                .header("X-Authenticated-User", username)
                                .header("X-User-Role", String.join(",", roles))
                                .build();
                        return chain.filter(exchange.mutate().request(modifiedRequest).build());
                    } else {
                        return onError(exchange, HttpStatus.UNAUTHORIZED, "Invalid API key");
                    }
                })
                .onErrorResume(WebClientResponseException.class, ex -> {
                    HttpStatusCode statusCode = ex.getStatusCode();
                    if (statusCode.value() == HttpStatus.TOO_MANY_REQUESTS.value()) {
                        return onError(exchange, HttpStatus.TOO_MANY_REQUESTS, "Auth service rate limit exceeded");
                    }
                    if (statusCode.is4xxClientError()) {
                        return onError(exchange, HttpStatus.UNAUTHORIZED, "Invalid API key");
                    }
                    return onError(exchange, HttpStatus.SERVICE_UNAVAILABLE, "Auth service unavailable");
                })
                .onErrorResume(WebClientRequestException.class,
                        ex -> onError(exchange, HttpStatus.SERVICE_UNAVAILABLE, "Auth service unavailable"));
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
