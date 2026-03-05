package raf.ppantic.accomodation_service.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PriceCalculationResponse {
    private Long unitId;
    private LocalDate startDate;
    private LocalDate endDate;
    private int nights;
    private double basePricePerNight;
    private double appliedMultiplier;
    private double facilitiesExtraCost;
    private double totalPrice;
}
