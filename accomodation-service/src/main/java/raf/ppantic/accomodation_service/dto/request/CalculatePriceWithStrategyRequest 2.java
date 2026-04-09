package raf.ppantic.accomodation_service.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import raf.ppantic.accomodation_service.entity.PricingStrategyType;

import java.time.LocalDate;

@Data
@Schema(description = "Request for price calculation with strategy")
public class CalculatePriceWithStrategyRequest {
    @NotNull(message = "Unit ID is required")
    private Long unitId;

    @NotNull(message = "Start date is required")
    private LocalDate startDate;

    @NotNull(message = "End date is required")
    private LocalDate endDate;

    @Positive(message = "Guest count must be positive")
    @Schema(description = "Number of guests (for capacity validation)")
    private int guestCount = 1;

    @Schema(description = "Explicit strategy type. If null, auto-selection applies business rules.")
    private PricingStrategyType strategyType;

    @Schema(description = "Promo code (only used if strategyType is PROMO_CODE)")
    private String promoCode;
}
