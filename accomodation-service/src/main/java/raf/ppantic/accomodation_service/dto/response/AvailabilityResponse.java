package raf.ppantic.accomodation_service.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AvailabilityResponse {
    private Long id;
    private Long unitId;
    private LocalDate blockedDateStart;
    private LocalDate blockedDateEnd;
}
