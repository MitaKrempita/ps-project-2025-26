package raf.ppantic.accomodation_service.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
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
    @Schema(description = "Blocked string start date", example = "5.3.2026")
    private LocalDate blockedDateStart;

    @NotNull(message = "End date is required")
    @Schema(description = "Blocked string end date", example = "5.3.2026")
    private LocalDate blockedDateEnd;

    @Schema(description = "Reason for blocking dates", example = "Scheduled maintenance")
    private String reason;
}