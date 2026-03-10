package raf.ppantic.accomodation_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import raf.ppantic.accomodation_service.entity.PriceTier;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface PriceTierRepository extends JpaRepository<PriceTier, Long> {
    List<PriceTier> findByUnit_Id(Long unitId);

    @Query("SELECT p FROM PriceTier p WHERE p.unit.id = :unitId " +
            "AND p.startDate <= :date AND p.endDate >= :date")
    Optional<PriceTier> findActiveForDate(@Param("unitId") Long unitId,
                                          @Param("date") LocalDate date);
}
