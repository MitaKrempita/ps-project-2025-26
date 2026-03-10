package raf.ppantic.accomodation_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import raf.ppantic.accomodation_service.entity.Unit;

import java.util.List;

@Repository
public interface UnitRepository extends JpaRepository<Unit, Long> {
    List<Unit> findByUnitTypeAndAddress_City(String unitType, String address);
    List<Unit> findByUnitType(String unitType);
    List<Unit> findByAddress_City(String city);
}
