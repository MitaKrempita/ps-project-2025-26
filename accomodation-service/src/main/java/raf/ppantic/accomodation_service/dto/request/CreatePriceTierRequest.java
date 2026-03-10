package raf.ppantic.accomodation_service.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreatePriceTierRequest {

    @NotNull
    private Long unitId;

    @NotBlank(message = "Name is required")
    @Schema(description = "Travel deal name", example = "Summer getaway")
    private String name;

    @NotNull
    @Positive(message = "Multiplier must be positive")
    @Schema(description = "Price multiplier / discount", example = "0.8")
    private Double multiplier;

    @NotNull(message = "Start date is required")
    @Schema(description = "Arrival date", example = "23.6.2026")
    private LocalDate startDate;

    @NotNull(message = "End date is required")
    @Schema(description = "Departure date", example = "23.6.2026")
    private LocalDate endDate;
}
