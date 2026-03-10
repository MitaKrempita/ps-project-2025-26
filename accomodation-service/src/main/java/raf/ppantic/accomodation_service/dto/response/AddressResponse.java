package raf.ppantic.accomodation_service.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Address details returned by the API")
public class AddressResponse {
    private Long id;
    private String city;
    private String zipCode;
    private String streetAddress;
}
