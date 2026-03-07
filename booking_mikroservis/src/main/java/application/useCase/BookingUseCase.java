package application.useCase;

import domain.model.BookingModel;
import domain.repository.BookingRepository;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class BookingUseCase {
    private final BookingRepository bookingRepository;

    public BookingUseCase(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

    public Optional<BookingModel> findBookingById(Integer id) {
       return bookingRepository.findById(id);
    }
    public List<BookingModel> findAllBookings() {
        return bookingRepository.findAll();
    }
    public List<BookingModel> findAllBookingsByGuestId(Integer id) {
        return bookingRepository.findAllByGuestId(id);
    }
    public BookingModel createBooking(BookingModel bookingModel) {
        return bookingRepository.save(bookingModel);
    }
    public BookingModel updateBooking(BookingModel bookingModel) {
        return bookingRepository.update(bookingModel);
    }
    public void deleteBooking(BookingModel bookingModel) {
       bookingRepository.delete(bookingModel);
    }
    public List<BookingModel> findAllBookingBetweenDates(Date start, Date end) {
       return bookingRepository.findAllBookingsBetweenDates(start , end);
    }
    public void cancelBooking(Integer bookingId) {
        bookingRepository.cancelBooking(bookingId);
    }
    public void confirmBooking(Integer bookingId) {
        bookingRepository.confirmBooking(bookingId);
    }
}
