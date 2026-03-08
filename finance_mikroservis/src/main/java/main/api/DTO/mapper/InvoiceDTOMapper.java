package main.api.DTO.mapper;

import main.api.DTO.request.InvoiceRequestDTO;
import main.api.DTO.response.InvoiceResponseDTO;
import main.domain.models.InvoiceModel;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface InvoiceDTOMapper {
    InvoiceModel zaDomen(InvoiceRequestDTO invoiceRequestDTO);
    InvoiceResponseDTO zaResponse(InvoiceModel invoiceModel);
}
