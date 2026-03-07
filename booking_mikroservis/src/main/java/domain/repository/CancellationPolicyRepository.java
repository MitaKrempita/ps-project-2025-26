package domain.repository;

import domain.model.CancellationPolicyModel;

public interface CancellationPolicyRepository {
    CancellationPolicyModel save(CancellationPolicyModel cancellationPolicyModel);
    CancellationPolicyModel update(CancellationPolicyModel cancellationPolicyModel);
    void delete(CancellationPolicyModel cancellationPolicyModel);

}
