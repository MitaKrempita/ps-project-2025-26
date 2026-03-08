package main.application.useCase;

import main.domain.models.InvoiceModel;
import main.domain.repositorys.InvoiceRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class InvoiceUseCase {
    private final InvoiceRepository invoiceRepository;

    public InvoiceUseCase(InvoiceRepository invoiceRepository) {
        this.invoiceRepository = invoiceRepository;
    }
    public Optional<InvoiceModel> findById(Integer id) {return invoiceRepository.findById(id);}
    public List<InvoiceModel> findAll() {return invoiceRepository.findAll();}
    public InvoiceModel save(InvoiceModel invoiceModel) {return invoiceRepository.save(invoiceModel);}
    public InvoiceModel update(InvoiceModel invoiceModel) {return invoiceRepository.save(invoiceModel);}
    public void delete(InvoiceModel invoiceModel) {invoiceRepository.delete(invoiceModel);}
}
