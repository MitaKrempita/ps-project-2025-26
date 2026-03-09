package main.api.endpoints;

import jakarta.validation.Valid;
import main.api.DTO.mapper.InvoiceDTOMapper;
import main.api.DTO.request.InvoiceRequestDTO;
import main.api.DTO.response.InvoiceResponseDTO;
import main.application.useCase.InvoiceUseCase;
import main.domain.models.InvoiceModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/invoice")
public class InvoiceApi {
    private final InvoiceDTOMapper mapper;
    private final InvoiceUseCase useCase;
    public InvoiceApi(InvoiceDTOMapper mapper, InvoiceUseCase useCase) {
        this.mapper = mapper;
        this.useCase = useCase;
    }
    @GetMapping("/all")
    public List<InvoiceResponseDTO> all() {
        return useCase.findAll()
                .stream()
                .map(mapper::zaResponse)
                .toList();
    }
    @GetMapping("/{id}")
    public ResponseEntity<InvoiceResponseDTO> findById(@PathVariable Integer id) {
        return useCase.findById(id)
                .map(mapper::zaResponse)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    @PostMapping
    public ResponseEntity<InvoiceResponseDTO> save(@RequestBody InvoiceRequestDTO invoiceRequestDTO) {
        try {
            InvoiceModel model = mapper.zaDomen(invoiceRequestDTO);
            model.setId(null);
            model = useCase.save(model);  // ovde će baciti exception ako booking ne postoji
            InvoiceResponseDTO responseDTO = mapper.zaResponse(model);
            return ResponseEntity.created(URI.create("/invoices/"+model.getId())).body(responseDTO);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }
    @PutMapping("/{id}")
    public ResponseEntity<InvoiceResponseDTO> update(@PathVariable Integer id, @RequestBody InvoiceRequestDTO invoiceRequestDTO) {
        InvoiceModel model = mapper.zaDomen(invoiceRequestDTO);
        model.setId(id);
        model = useCase.update(model);
        InvoiceResponseDTO responseDTO = mapper.zaResponse(model);
        return ResponseEntity.ok(responseDTO);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        Optional<InvoiceModel> model = useCase.findById(id);
        if(model.isEmpty()) {
            return  ResponseEntity.notFound().build();
        }
        useCase.delete(model.get());
        return ResponseEntity.noContent().build();
    }
    @GetMapping("/bookings/{bookingId}/total")
    public ResponseEntity<Double> getTotal(@Valid @PathVariable Integer bookingId)
    {
        return ResponseEntity.ok().body(useCase.totalByBookingId(bookingId));
    }
}
