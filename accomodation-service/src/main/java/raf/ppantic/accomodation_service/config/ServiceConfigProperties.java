package raf.ppantic.accomodation_service.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.stereotype.Component;

@Data
@Component
@RefreshScope
@ConfigurationProperties(prefix = "ppantic")
public class ServiceConfigProperties {
    private Services services = new Services();
    private Resilience resilience = new Resilience();
    private RateLimit rateLimit = new RateLimit();

    @Data
    public static class Services {
        private Maintenance maintenance = new Maintenance();
    }

    @Data
    public static class Maintenance {
        private String url = "http://localhost:8082";
    }

    @Data
    public static class Resilience {
        private Circuitbreaker circuitbreaker = new Circuitbreaker();
        private Retry retry = new Retry();
    }

    @Data
    public static class Circuitbreaker {
        private int slidingWindowSize = 10;
        private int failureRateThreshold = 50;
        private String waitInOpenState = "10s";
    }

    @Data
    public static class Retry {
        private int maxAttempts = 3;
        private String waitDuration = "500ms";
    }

    @Data
    public static class RateLimit {
        private boolean enabled = true;
        private int requestsPerSecond = 10;
    }
}
