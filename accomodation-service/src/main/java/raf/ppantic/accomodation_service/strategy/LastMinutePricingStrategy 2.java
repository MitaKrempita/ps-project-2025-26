package raf.ppantic.accomodation_service.strategy;

import org.springframework.stereotype.Component;
import raf.ppantic.accomodation_service.entity.PricingStrategyType;
import raf.ppantic.accomodation_service.entity.Unit;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

@Component
public class LastMinutePricingStrategy implements PricingStrategy {

    @Override
    public PricingStrategyType getType() {
        return PricingStrategyType.LAST_MINUTE;
    }

    @Override
    public double calculateMultiplier(Unit unit, LocalDate startDate, LocalDate endDate) {
        long daysUntil = ChronoUnit.DAYS.between(LocalDate.now(), startDate);
        if (daysUntil >= 0 && daysUntil <= 7) return 0.85;
        return 1.0;
    }

    @Override
    public String getDescription() {
        return "Last-minute booking discount";
    }
}
