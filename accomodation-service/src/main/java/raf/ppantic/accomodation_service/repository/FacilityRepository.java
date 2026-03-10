package raf.ppantic.accomodation_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import raf.ppantic.accomodation_service.entity.Facility;

@Repository
public interface FacilityRepository  extends JpaRepository<Facility, Long> {
}
