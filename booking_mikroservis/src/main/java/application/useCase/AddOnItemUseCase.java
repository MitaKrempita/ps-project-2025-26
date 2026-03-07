package application.useCase;

import domain.model.AddOnItemModel;
import domain.repository.AddOnItemRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AddOnItemUseCase {
    private final AddOnItemRepository repository;
    public AddOnItemUseCase(AddOnItemRepository repository) {
        this.repository = repository;
    }

    public Optional<AddOnItemModel> findById(Integer id) {
        return repository.findById(id);
    }
    public AddOnItemModel save(AddOnItemModel addOnItemModel) {
        return repository.save(addOnItemModel);
    }
    public List<AddOnItemModel> findAllByBookingId(Integer id) {
        return repository.findAllByBookingId(id);
    }
    public Double totalByBookingId(Integer id) {
        return repository.findAllByBookingId(id).stream().mapToDouble(AddOnItemModel::getPrice).sum();
    }
}
