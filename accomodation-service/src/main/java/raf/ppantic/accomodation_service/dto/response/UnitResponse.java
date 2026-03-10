package raf.ppantic.accomodation_service.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Unit details returned by the API")
public class UnitResponse {
    private Long id;
    private String name;
    private String unitType;
    private double basePricePerNight;
    private AddressResponse address;
    private List<FacilityResponse> facilities;
}
