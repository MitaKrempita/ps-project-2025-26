package main.application.useCase;

import main.application.payment.factory.PaymentStrategyFactory;
import main.application.payment.strategy.PaymentStrategy;
import main.domain.models.PaymentMethodModel;
import main.domain.models.TransactionModel;
import main.domain.repositorys.TransactionRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TransactionUseCase {
    private final TransactionRepository repository;
    private final PaymentMethodUseCase paymentMethodUseCase;
    private final PaymentStrategyFactory paymentStrategyFactory;
    public TransactionUseCase(TransactionRepository repository, PaymentMethodUseCase paymentMethodUseCase, PaymentStrategyFactory paymentStrategyFactory) {
        this.repository = repository;
        this.paymentMethodUseCase = paymentMethodUseCase;
        this.paymentStrategyFactory = paymentStrategyFactory;
    }
    public TransactionModel save(TransactionModel transactionModel) {
        PaymentMethodModel model = paymentMethodUseCase.findById(transactionModel.getPaymentMethodId())
                        .orElseThrow(() -> new IllegalArgumentException("Invalid payment method"));
        PaymentStrategy paymentStrategy = paymentStrategyFactory.create(model.getMethodName());
        paymentStrategy.processPayment(transactionModel);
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
