package raf.ppantic.accomodation_service.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateAvailabilityRequest {

    @NotNull
    private Long unitId;

    @NotNull(message = "Start date is required")
    private LocalDate blockedDateStart;

    @NotNull(message = "End date is required")
    private LocalDate blockedDateEnd;
}