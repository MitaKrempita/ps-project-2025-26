package main.application.client.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import main.application.client.BookingClient;
import main.application.client.dto.BookingDTO;
import main.application.client.dto.BookingFinancialSummaryDTO;
import main.application.exception.BookingServiceUnavailableException;

@Service
public class BookingClientService {
    private final BookingClient bookingClient;
    private final static Logger logger = LoggerFactory.getLogger(BookingClientService.class);

    public BookingClientService(BookingClient bookingClient) {
        this.bookingClient = bookingClient;
    }

    @CircuitBreaker(name = "bookingService", fallbackMethod = "fallbackFindBookingById")
    @Retry(name = "bookingService")
    public BookingDTO findBookingById(Integer id) {
        return bookingClient.findBookingById(id);
    }

    public BookingDTO fallbackFindBookingById(Integer id, Throwable throwable) {
        logger.error("Error occurred while fetching booking by ID: {}", id, throwable);
        throw new BookingServiceUnavailableException("Booking service is currently unavailable. Please try again later.");
    }


    @CircuitBreaker(name = "bookingService", fallbackMethod = "fallbackTotalPrice")
    @Retry(name = "bookingService")
    public Double totalPrice(Integer id) {
        return bookingClient.totalPrice(id);
    }

    public Double fallbackTotalPrice(Integer id, Throwable throwable) {
        logger.error("Error occurred while fetching total price for booking ID: {}", id, throwable);
        throw new BookingServiceUnavailableException("Booking service is currently unavailable. Please try again later.");
    }

    @CircuitBreaker(name = "bookingService", fallbackMethod = "fallbackFindFinancialSummaryById")
    @Retry(name = "bookingService")
    public BookingFinancialSummaryDTO findFinancialSummaryById(Integer id) {
        return bookingClient.findFinancialSummaryById(id);
    }

    public BookingFinancialSummaryDTO fallbackFindFinancialSummaryById(Integer id, Throwable throwable) {
        logger.error("Error occurred while fetching financial summary for booking ID: {}", id, throwable);
        throw new BookingServiceUnavailableException("Booking service is currently unavailable. Please try again later.");
    }
}
