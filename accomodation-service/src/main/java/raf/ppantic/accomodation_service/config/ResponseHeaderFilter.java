package raf.ppantic.accomodation_service.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpServletResponseWrapper;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@Order(2)
public class ResponseHeaderFilter extends OncePerRequestFilter {
    private static final String SERVICE_NAME = "accomodation-service";

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        long startTime = System.currentTimeMillis();
        response.setHeader("X-Service-Name", SERVICE_NAME);
        response.setHeader("X-Service-Status", "healthy");

        HttpServletResponseWrapper wrapper = new HttpServletResponseWrapper(response) {
            @Override
            public void flushBuffer() throws IOException {
                long duration = System.currentTimeMillis() - startTime;
                setHeader("X-Processing-Time", duration + "ms");
                super.flushBuffer();
            }
        };

        filterChain.doFilter(request, wrapper);
    }
}
