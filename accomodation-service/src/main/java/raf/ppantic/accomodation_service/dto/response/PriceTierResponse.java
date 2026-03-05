package raf.ppantic.accomodation_service.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PriceTierResponse {
    private Long id;
    private String name;
    private double multiplier;
    private LocalDate startDate;
    private LocalDate endDate;
}
