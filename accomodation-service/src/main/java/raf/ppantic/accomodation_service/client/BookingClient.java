package raf.ppantic.accomodation_service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(name = "booking-service", url = "${booking-service.url:http://localhost:8083}")
public interface BookingClient {
    @GetMapping("/bookings")
    List<BookingDTO> getBookingsByUnitId(@RequestParam("unitId") Long unitId);

    @GetMapping("/bookings/{id}")
    BookingDTO getBookingById(@PathVariable("id") Long bookingId);

    record BookingDTO(
            Long id,
            Long unitId,
            Long guestId,
            String startDate,
            String endDate,
            String status,
            Double totalPrice
    ) {};
}
