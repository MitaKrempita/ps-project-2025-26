package raf.ppantic.accomodation_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import raf.ppantic.accomodation_service.entity.Address;

@Repository
public interface AddressRepository extends JpaRepository<Address, Long> {
}
