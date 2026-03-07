package infrastructure.mapper.repositories;

import domain.model.CancellationPolicyModel;
import domain.repository.CancellationPolicyRepository;
import infrastructure.mapper.entity.CancellationPolicyMapper;
import infrastructure.persistance.CancellationPolicyEntity;
import org.springframework.stereotype.Repository;

@Repository
public class CancellationPolicyJpaRepository implements CancellationPolicyRepository {

    private final SpringCancellationPolicyRepository cancellationPolicyRepository;
    private final CancellationPolicyMapper cancellationPolicyMapper;

    public CancellationPolicyJpaRepository(SpringCancellationPolicyRepository cancellationPolicyRepository, CancellationPolicyMapper cancellationPolicyMapper) {
        this.cancellationPolicyRepository = cancellationPolicyRepository;
        this.cancellationPolicyMapper = cancellationPolicyMapper;
    }

    @Override
    public CancellationPolicyModel save(CancellationPolicyModel cancellationPolicyModel) {
        CancellationPolicyEntity cancellationPolicyEntity = cancellationPolicyMapper.zaEntity(cancellationPolicyModel);
        cancellationPolicyEntity.setId(0);
        cancellationPolicyEntity =  cancellationPolicyRepository.save(cancellationPolicyEntity);
        return cancellationPolicyMapper.zaDomen(cancellationPolicyEntity);
    }

    @Override
    public CancellationPolicyModel update(CancellationPolicyModel cancellationPolicyModel) {
        CancellationPolicyEntity entity = cancellationPolicyMapper.zaEntity(cancellationPolicyModel);
        entity = cancellationPolicyRepository.save(entity);
        return cancellationPolicyMapper.zaDomen(entity);
    }

    @Override
    public void delete(CancellationPolicyModel cancellationPolicyModel) {
        CancellationPolicyEntity entity = cancellationPolicyMapper.zaEntity(cancellationPolicyModel);
        cancellationPolicyRepository.delete(entity);
    }
}
