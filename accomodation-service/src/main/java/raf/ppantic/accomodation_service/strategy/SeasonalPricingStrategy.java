package raf.ppantic.accomodation_service.strategy;

import org.springframework.stereotype.Component;
import raf.ppantic.accomodation_service.entity.PricingStrategyType;
import raf.ppantic.accomodation_service.entity.Unit;

import java.time.LocalDate;
import java.time.Month;

@Component
public class SeasonalPricingStrategy implements PricingStrategy {
    @Override public PricingStrategyType getType() { return PricingStrategyType.SEASONAL; }

    @Override
    public double calculateMultiplier(Unit unit, LocalDate startDate, LocalDate endDate) {
        Month month = startDate.getMonth();
        if (month == Month.JUNE || month == Month.JULY || month == Month.AUGUST) return 1.4;
        if (month == Month.DECEMBER || month == Month.JANUARY) return 1.2;
        return 1.0;
    }

    @Override public String getDescription() { return "Seasonal pricing (High/Low/Peak)"; }
}
