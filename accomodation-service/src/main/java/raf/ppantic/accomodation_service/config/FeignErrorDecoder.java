package raf.ppantic.accomodation_service.config;

import feign.FeignException;
import feign.Response;
import feign.codec.ErrorDecoder;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class FeignErrorDecoder implements ErrorDecoder {
    private ErrorDecoder defaultDecoder = new Default();

    @Override
    public Exception decode(String methodKey, Response response) {
        int status = response.status();

        if (status >= 400 && status < 500) {
            log.error("Feign client error from maintenance-service: status={}, reason={}", status, response.reason());
            return new FeignClientException(status, "Client error from maintenance-service: " + response.reason());
        }

        if (status >= 500) {
            log.error("Feign server error from maintenance-service: status={}, reason={}", status, response.reason());
            return new FeignServerException(status, "Server error from maintenance-service: " + response.reason());
        }

        return defaultDecoder.decode(methodKey, response);
    }

    @Getter
    public static class FeignClientException extends RuntimeException {
        private final int statusCode;
        private FeignClientException(int statusCode, String message) {
            super(message);
            this.statusCode = statusCode;
        }
    }

    @Getter
    public static class FeignServerException extends RuntimeException {
        private final int statusCode;
        private FeignServerException(int statusCode, String message) {
            super(message);
            this.statusCode = statusCode;
        }
    }
}
