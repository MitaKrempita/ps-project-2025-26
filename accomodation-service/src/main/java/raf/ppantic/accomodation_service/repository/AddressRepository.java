package raf.ppantic.accomodation_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import raf.ppantic.accomodation_service.entity.Address;

public interface AddressRepository extends JpaRepository<Address, Long> {
}
