package raf.ppantic.accomodation_service.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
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
    @Schema(description = "Unit name", example = "Apartment 1")
    private String name;

    @NotBlank(message = "Unit type is required")
    @Schema(description = "Unit type", example = "Hostel")
    private String unitType;

    @NotBlank(message = "Base price is required")
    @Positive(message = "Base price must be positive")
    @Schema(description = "Base price per night", example = "100.00")
    private double basePrice;

    @NotNull(message = "Address is required")
    @Schema(description = "Unit address")
    private Long addressId;

    @Schema(description = "List of available facilities")
    private List<Long> facilityIds = new ArrayList<>();
}
