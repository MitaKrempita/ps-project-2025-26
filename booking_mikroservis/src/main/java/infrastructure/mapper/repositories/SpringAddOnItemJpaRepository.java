package infrastructure.mapper.repositories;

import infrastructure.persistance.AddOnItemEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SpringAddOnItemJpaRepository extends JpaRepository<AddOnItemEntity, Integer> {
    List<AddOnItemEntity> findAllByBookingId(Integer bookingId);
}
