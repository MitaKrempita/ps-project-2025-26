package raf.ppantic.accomodation_service.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Availability details returned by the API")
public class AvailabilityResponse {
    private Long id;
    private Long unitId;
    private LocalDate blockedDateStart;
    private LocalDate blockedDateEnd;
    private String reason;
}
