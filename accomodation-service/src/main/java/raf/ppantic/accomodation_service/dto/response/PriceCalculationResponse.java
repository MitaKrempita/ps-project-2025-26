package raf.ppantic.accomodation_service.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Price calculation details returned by the API")
public class PriceCalculationResponse {
    private Long unitId;
    private LocalDate startDate;
    private LocalDate endDate;
    private int nights;
    private double basePricePerNight;
    private double appliedMultiplier;
    private double facilitiesExtraCost;
    private double totalPrice;
    private double cleaningFee;

    @Schema(description = "Applied pricing strategy type")
    private String appliedStrategy;

    @Schema(description = "Strategy details/description")
    private String strategyDescription;
}
