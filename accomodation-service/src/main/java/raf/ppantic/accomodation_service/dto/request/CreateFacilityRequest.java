package raf.ppantic.accomodation_service.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateFacilityRequest {
    @NotBlank(message = "Name is required")
    @Schema(description = "Name of the facility", example = "Apartman 1")
    private String name;

    @PositiveOrZero(message = "Extra cost cannot be negative")
    @Schema(description = "Extra cost for additional features", example = "100.00")
    private double extraCost;
}
