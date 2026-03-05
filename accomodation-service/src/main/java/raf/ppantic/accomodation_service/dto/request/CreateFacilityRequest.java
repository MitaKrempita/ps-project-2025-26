package raf.ppantic.accomodation_service.dto.request;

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
    private String name;
    @PositiveOrZero(message = "Extra cost cannot be negative")
    private double extraCost;
}
