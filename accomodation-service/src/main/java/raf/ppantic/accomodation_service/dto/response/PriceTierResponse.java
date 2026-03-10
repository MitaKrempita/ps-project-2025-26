package raf.ppantic.accomodation_service.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Price tier details returned by the API")
public class PriceTierResponse {
    private Long id;
    private String name;
    private double multiplier;
    private LocalDate startDate;
    private LocalDate endDate;
}
