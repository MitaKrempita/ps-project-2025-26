package raf.ppantic.accomodation_service.strategy;

import raf.ppantic.accomodation_service.entity.PricingStrategyType;
import raf.ppantic.accomodation_service.entity.Unit;

import java.time.LocalDate;

public interface PricingStrategy {
    PricingStrategyType getType();
    double calculateMultiplier(Unit unit, LocalDate startDate, LocalDate endDate);
    String getDescription();
}
