package raf.ppantic.accomodation_service.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

@Slf4j
@Component
@Order(3)
public class RateLimitFilter extends OncePerRequestFilter {
    private final ServiceConfigProperties configProperties;
    private final ConcurrentHashMap<String, AtomicInteger> requestCounts = new ConcurrentHashMap<>();

    public RateLimitFilter(@Qualifier("ppantic-raf.ppantic.accomodation_service.config.ServiceConfigProperties") ServiceConfigProperties configProperties) {
        this.configProperties = configProperties;
        Executors.newSingleThreadScheduledExecutor().scheduleAtFixedRate(this::resetCounters, 1, 1, TimeUnit.SECONDS);
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String path = request.getRequestURI();
        if (path.startsWith("/swagger-ui") || path.startsWith("/v3/api-docs") || path.startsWith("/actuator")) {
            filterChain.doFilter(request, response);
            return;
        }

        ServiceConfigProperties.RateLimit rateLimit = configProperties.getRateLimit();
        if (rateLimit == null || !rateLimit.isEnabled()) {
            filterChain.doFilter(request, response);
            return;
        }

        String clientKey = getClientKey(request);
        int maxRequests = configProperties.getRateLimit().getRequestsPerSecond();
        AtomicInteger currentCount = requestCounts.computeIfAbsent(clientKey, k -> new AtomicInteger(0));
        int count = currentCount.incrementAndGet();

        response.setHeader("X-RateLimit-Limit", String.valueOf(maxRequests));

        if (count > maxRequests) {
            response.setHeader("X-RateLimit-Remaining", "0");
            response.setStatus(HttpStatus.TOO_MANY_REQUESTS.value());
            response.setContentType("application/json");
            response.getWriter().write("{\"error\":\"Too Many Requests\",\"message\":\"Rate limit exceeded. Please try again later.\"}");
            return;
        }

        response.setHeader("X-RateLimit-Remaining", String.valueOf(maxRequests - count));
        filterChain.doFilter(request, response);
    }

    private String getClientKey(HttpServletRequest request) {
        String apiKey = request.getHeader("X-API-KEY");
        if (apiKey != null || !apiKey.trim().isEmpty()) {
            return "api: "  + apiKey;
        }
        return "ip: "  + request.getRemoteAddr();
    }

    private void resetCounters() {
        requestCounts.clear();
    }
}