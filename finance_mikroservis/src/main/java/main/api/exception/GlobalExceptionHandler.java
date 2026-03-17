package main.api.exception;

import feign.RetryableException;
import io.github.resilience4j.circuitbreaker.CallNotPermittedException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import main.application.exception.BookingServiceUnavailableException;

import java.time.Instant;
import java.time.format.DateTimeFormatter;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ExceptionDTO> handleIllegalArgumentException(IllegalArgumentException e) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ExceptionDTO("BAD_REQUEST", e.getMessage(), dateFormater(Instant.now()), "IllegalArgumentException"));
    }
    @ExceptionHandler(BookingServiceUnavailableException.class)
    public ResponseEntity<ExceptionDTO> handleBookingServiceUnavailableException(BookingServiceUnavailableException e) {
        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
                    .body(new ExceptionDTO("SERVICE_UNAVAILABLE", e.getMessage(),  dateFormater(Instant.now()), "BookingServiceUnavailableException"));
    }
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ExceptionDTO> handleException(Exception e) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ExceptionDTO("INTERNAL_SERVER_ERROR", e.getMessage(),  dateFormater(Instant.now()), "Exception"));
    }
    public static String dateFormater(Instant instant)
    {
        return DateTimeFormatter.ISO_INSTANT.format(instant);
    }
}
