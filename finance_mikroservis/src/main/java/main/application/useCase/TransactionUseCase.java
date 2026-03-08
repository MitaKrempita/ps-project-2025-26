package main.application.useCase;

import main.api.DTO.mapper.TransactionDTOMapper;
import main.domain.models.TransactionModel;
import main.domain.repositorys.TransactionRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TransactionUseCase {
    private final TransactionRepository repository;
    public TransactionUseCase(TransactionRepository repository) {
        this.repository = repository;
    }
    public TransactionModel save(TransactionModel transactionModel) {
        return repository.save(transactionModel);
    }
    public List<TransactionModel> findAll() {
        return repository.findAll();
    }
    public Optional<TransactionModel> findById(Integer id) {
        return repository.findById(id);
    }
    public void delete(Integer id) {
        repository.delete(id);
    }
    public TransactionModel update(TransactionModel transactionModel) {
        return repository.update(transactionModel);
    }
}
