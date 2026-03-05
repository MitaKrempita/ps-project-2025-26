package raf.ppantic.accomodation_service.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateUnitRequest {
    @NotBlank(message = "Name is required")
    private String name;

    @NotBlank(message = "Unit type is required")
    private String unitType;

    @NotBlank(message = "Base price is required")
    @Positive(message = "Base price must be positive")
    private double basePrice;

    @NotNull(message = "Address is required")
    private Long addressId;

    private List<Long> facilityIds = new ArrayList<>();
}
