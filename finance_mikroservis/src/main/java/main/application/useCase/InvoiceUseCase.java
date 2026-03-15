package main.application.useCase;

import main.application.client.BookingClient;
import main.domain.models.InvoiceModel;
import main.domain.repositorys.InvoiceRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class InvoiceUseCase {
    private final InvoiceRepository invoiceRepository;
    private final BookingClient bookingClient;

    public InvoiceUseCase(InvoiceRepository invoiceRepository, BookingClient bookingClient) {
        this.invoiceRepository = invoiceRepository;
        this.bookingClient = bookingClient;
    }

    public Optional<InvoiceModel> findById(Integer id) {return invoiceRepository.findById(id);}
    public List<InvoiceModel> findAll() {return invoiceRepository.findAll();}
    public InvoiceModel update(InvoiceModel invoiceModel) {return invoiceRepository.save(invoiceModel);}
    public void delete(InvoiceModel invoiceModel) {invoiceRepository.delete(invoiceModel);}

    public InvoiceModel save(InvoiceModel invoiceModel) {
      try{
          bookingClient.findBookingById(invoiceModel.getBookingId());
      }
      catch (Exception e)
      {
          throw new IllegalArgumentException("Ne postoji booking");
      }
      return invoiceRepository.save(invoiceModel);
    }
    public Double totalByBookingId(Integer bookingId)
    {
        return invoiceRepository.findAllByBookingId(bookingId).stream().mapToDouble(InvoiceModel::getTotalAmount).sum();
    }

}
