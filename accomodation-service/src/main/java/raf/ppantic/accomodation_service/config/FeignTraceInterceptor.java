package raf.ppantic.accomodation_service.config;

import feign.RequestInterceptor;
import feign.RequestTemplate;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;

@Component
public class FeignTraceInterceptor implements RequestInterceptor {
    private static final String CORRELATION_HEADER = "X-Correlation-ID";
    private static final String MDC_KEY = "traceId";

    @Override
    public void apply(RequestTemplate requestTemplate) {
        String traceId = MDC.get(MDC_KEY);
        System.out.println("FEIGN TRACE ID: " + traceId);
        if (traceId != null) {
            requestTemplate.header(CORRELATION_HEADER, traceId);
        }
    }
}
