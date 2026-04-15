package raf.ppantic.gateway.filter;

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
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;

@Slf4j
@Component
public class RoleBasedAccessFilter implements GlobalFilter, Ordered {
    private static final List<PathAccessRule> ACCESS_RULES = List.of(
            new PathAccessRule("/units", List.of("ADMIN"), List.of("DELETE")),
            new PathAccessRule("/facilities", List.of("ADMIN"), List.of("POST", "DELETE")),
            new PathAccessRule("/workers", List.of("ADMIN"), List.of("POST", "PUT", "DELETE")),
            new PathAccessRule("/work-orders", List.of("ADMIN"), List.of("POST", "PATCH")),
            new PathAccessRule("/addresses", List.of("ADMIN"), List.of("POST", "PUT", "DELETE")),
            new PathAccessRule("/api/adventures", List.of("ADMIN", "GUIDE"), List.of("POST", "PUT")),
            new PathAccessRule("/api/adventures", List.of("ADMIN"), List.of("DELETE")),
            new PathAccessRule("/api/guides", List.of("ADMIN"), List.of("POST", "DELETE")),
            new PathAccessRule("/api/guides", List.of("ADMIN", "GUIDE"), List.of("PUT"))

            );

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        ServerHttpRequest request = exchange.getRequest();
        String path = request.getURI().getPath();
        String method =  request.getMethod().name();

        String rolesHeader = request.getHeaders().getFirst("X-User-Role");
        if (rolesHeader == null) {
            return chain.filter(exchange);
        }
        
        List<String> userRoles = List.of(rolesHeader.split(","));

        for (PathAccessRule rule : ACCESS_RULES) {
            if (path.startsWith(rule.pathPrefix()) && rule.methods().contains(method)) {
                boolean hasRole = userRoles.stream().anyMatch(rule.allowedRoles()::contains);
                if (!hasRole) {
                    return onError(exchange, HttpStatus.FORBIDDEN,
                            "Access not allowed");
                }
                break;
            }
        }

        return chain.filter(exchange);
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
        return 0;
    }


    private record PathAccessRule(String pathPrefix, List<String> allowedRoles, List<String> methods) {}
}
