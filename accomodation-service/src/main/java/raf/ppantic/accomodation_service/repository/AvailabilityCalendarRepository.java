package raf.ppantic.accomodation_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import raf.ppantic.accomodation_service.entity.AvailabilityCalendar;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface AvailabilityCalendarRepository extends JpaRepository<AvailabilityCalendar, Long> {
    List<AvailabilityCalendar> findByUnit_Id(Long unitId);

    @Query("SELECT COUNT(a) > 0 FROM AvailabilityCalendar a WHERE a.unit.id = :unitId " +
            "AND a.blockedDateStart <= :endDate AND a.blockedDateEnd >= :startDate")
    boolean existsOverlap(@Param("unitId") Long unitId,
                          @Param("startDate") LocalDate startDate,
                          @Param("endDate") LocalDate endDate);
}
