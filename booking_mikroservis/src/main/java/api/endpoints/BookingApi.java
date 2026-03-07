package api.endpoints;

import jakarta.validation.Valid;
import api.DTO.request.BookingRequestDTO;
import api.DTO.response.BookingResponseDTO;
import application.useCase.BookingUseCase;
import domain.model.BookingModel;
import api.DTO.request.mapper.BookingMapperRequest;
import api.DTO.response.mapper.BookingMapperResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/bookings")
public class BookingApi {
    @Autowired private BookingMapperRequest bookingMapperRequest;
    @Autowired private BookingMapperResponse bookingMapperResponse;
    @Autowired
    private BookingUseCase bookingUseCase;

    @GetMapping("/all")
    public List<BookingResponseDTO> getAllBookings()
    {
        return bookingUseCase.findAllBookings()
                .stream()
                .map(bookingMapperResponse::zaResponse)
                .toList();
    }
    @GetMapping("/{id}")
    public ResponseEntity<BookingResponseDTO> getBookingById(@PathVariable int id)
    {
        return bookingUseCase.findBookingById(id)
                .map(bookingMapperResponse::zaResponse)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }
    @GetMapping("/guest/{guestId}")
    public List<BookingResponseDTO> getBookingByGuestId(@PathVariable int guestId)
    {
       return  bookingUseCase.findAllBookingsByGuestId(guestId)
                .stream()
                .map(bookingMapperResponse::zaResponse)
                .toList();
    }
    @PostMapping
    public ResponseEntity<BookingResponseDTO> createBooking(@Valid @RequestBody BookingRequestDTO bookingRequestDTO)
    {
        BookingModel bookingModel = bookingMapperRequest.zaDomen(bookingRequestDTO);
        BookingModel saved = bookingUseCase.createBooking(bookingModel);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(bookingMapperResponse.zaResponse(saved));
    }
    @PutMapping
    public ResponseEntity<BookingResponseDTO> updateBooking(@Valid @RequestBody BookingRequestDTO bookingRequestDTO)
    {
        BookingModel bookingModel = bookingMapperRequest.zaDomen(bookingRequestDTO);
        BookingModel saved = bookingUseCase.updateBooking(bookingModel);
        return ResponseEntity.ok()
                .body(bookingMapperResponse.zaResponse(saved));
    }
    @DeleteMapping
    public ResponseEntity<Void> deleteBooking(@Valid @RequestBody BookingRequestDTO bookingRequestDTO)
    {
        BookingModel bookingModel = bookingMapperRequest.zaDomen(bookingRequestDTO);
        bookingUseCase.deleteBooking(bookingModel);
        return ResponseEntity.noContent().build();
    }
}
