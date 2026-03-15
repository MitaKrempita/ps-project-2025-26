package infrastructure.repositories.spring;

import infrastructure.persistance.AddOnItemEntity;
import infrastructure.persistance.BookingEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

public interface SpringBookingJpaRepository extends JpaRepository<BookingEntity, Integer> {

    public List<BookingEntity> findAllByGuest_Id(Integer guestId);
    @Query("SELECT booking FROM BookingEntity booking WHERE " +
            "booking.startDate>=:start AND booking.endDate<=:end")
    public List<BookingEntity> findAllBookingsBetweenDates(
            @Param("start")Date start
            ,@Param("end") Date end);

    @Transactional
    @Modifying
    @Query("UPDATE BookingEntity booking SET booking.status= 'CONFIRMED' WHERE booking.id = :id")
    public int confirmBookingById(@Param("id")Integer bookingId);

    @Transactional
    @Modifying
    @Query("UPDATE BookingEntity  booking SET booking.status = 'CANCELED' WHERE booking.id = :id")
    public int cancelBookingById(@Param("id")Integer bookingId);

    @Query("SELECT booking.addOnItems FROM BookingEntity booking where booking.id = :bookingId")
    public List<AddOnItemEntity>  addOnItemsByBookingId(Integer bookingId);
}
