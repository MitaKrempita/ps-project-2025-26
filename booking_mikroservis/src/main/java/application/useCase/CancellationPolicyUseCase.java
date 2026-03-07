package application.useCase;

import domain.model.CancellationPolicyModel;
import domain.repository.CancellationPolicyRepository;
import org.springframework.stereotype.Service;

@Service
public class CancellationPolicyUseCase {
    private final CancellationPolicyRepository cancellationPolicyRepository;

    public CancellationPolicyUseCase(CancellationPolicyRepository cancellationPolicyRepository) {
        this.cancellationPolicyRepository = cancellationPolicyRepository;
    }
    public CancellationPolicyModel save(CancellationPolicyModel cancellationPolicyModel) {
        return cancellationPolicyRepository.save(cancellationPolicyModel);
    }
    public CancellationPolicyModel update(CancellationPolicyModel cancellationPolicyModel) {
    return cancellationPolicyRepository.update(cancellationPolicyModel);
    }
    public void delete(CancellationPolicyModel cancellationPolicyModel) {
        cancellationPolicyRepository.delete(cancellationPolicyModel);
    }
}
