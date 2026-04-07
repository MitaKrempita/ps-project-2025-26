package raf.ppantic.accomodation_service.strategy;

import org.springframework.stereotype.Component;
import raf.ppantic.accomodation_service.entity.PricingStrategyType;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Component
public class PricingStrategyContext {
    private final List<PricingStrategy> strategyList;

    public PricingStrategyContext(List<PricingStrategy> strategyList) {
        this.strategyList = strategyList;
    }

    public PricingStrategy getStrategy(PricingStrategyType type) {
        return strategyList.stream()
                .filter(strategy -> strategy.getType().equals(type))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Strategy not found: " + type));
    }

    public PricingStrategy autoSelectStrategy(LocalDate startDate) {
        long daysUntil = ChronoUnit.DAYS.between(LocalDate.now(), startDate);
        if (daysUntil >= 0 && daysUntil <= 7) return getStrategy(PricingStrategyType.LAST_MINUTE);
        return getStrategy(PricingStrategyType.SEASONAL);
    }
}
