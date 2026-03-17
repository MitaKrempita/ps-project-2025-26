package application.useCase;

import domain.model.BookingFinancialSummaryModel;
import domain.model.BookingModel;
import domain.repository.BookingRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class BookingUseCase {
    private final BookingRepository bookingRepository;
    private final AddOnItemUseCase addOnItemUseCase;
    private final BookingStatusLogUseCase bookingStatusLogUseCase;

    public BookingUseCase(BookingRepository bookingRepository, AddOnItemUseCase addOnItemUseCase, BookingStatusLogUseCase bookingStatusLogUseCase) {
        this.bookingRepository = bookingRepository;
        this.addOnItemUseCase = addOnItemUseCase;
        this.bookingStatusLogUseCase = bookingStatusLogUseCase;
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
    @Transactional
    public void deleteBooking(BookingModel bookingModel) {
        Integer id = bookingModel.getId();
        addOnItemUseCase.deleteAllByBookingId(id);
        bookingStatusLogUseCase.deleteAllByBookingId(id);
       bookingRepository.delete(bookingModel);
    }
    public List<BookingModel> findAllBookingBetweenDates(Date start, Date end) {
       return bookingRepository.findAllBookingsBetweenDates(start , end);
    }
    public Double totalPrice(Integer id)
    {
        double broj = bookingRepository.findById(id).map(BookingModel::getTotalPrice).orElse(0.0);
             broj += bookingRepository.addOnItemsByBookingId(id).stream().mapToDouble(addOnItem -> addOnItem.getPrice()).sum();
             return broj;
    }
    public void cancelBooking(Integer bookingId) {
        bookingRepository.cancelBooking(bookingId);
    }
    public void confirmBooking(Integer bookingId) {
        bookingRepository.confirmBooking(bookingId);
    }
    public Optional<BookingFinancialSummaryModel> findFinancialSummaryByBookingId(Integer id) {
        return bookingRepository.findFinancialSummaryByBookingId(id);
    }
}
