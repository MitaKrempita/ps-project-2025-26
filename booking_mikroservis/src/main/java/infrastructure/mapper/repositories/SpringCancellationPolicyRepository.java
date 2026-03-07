package infrastructure.mapper.repositories;

import infrastructure.persistance.CancellationPolicyEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringCancellationPolicyRepository extends JpaRepository<CancellationPolicyEntity,Integer> {

}
