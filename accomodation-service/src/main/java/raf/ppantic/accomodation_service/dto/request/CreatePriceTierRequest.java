package raf.ppantic.accomodation_service.dto.request;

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
    private String name;

    @NotNull
    @Positive(message = "Multiplier must be positive")
    private Double multiplier;

    @NotNull(message = "Start date is required")
    private LocalDate startDate;

    @NotNull(message = "End date is required")
    private LocalDate endDate;
}
