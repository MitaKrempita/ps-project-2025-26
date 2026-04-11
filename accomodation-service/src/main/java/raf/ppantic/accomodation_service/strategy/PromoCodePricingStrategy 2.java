package raf.ppantic.accomodation_service.strategy;

import org.springframework.stereotype.Component;
import raf.ppantic.accomodation_service.entity.PricingStrategyType;
import raf.ppantic.accomodation_service.entity.Unit;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

@Component
public class PromoCodePricingStrategy implements PricingStrategy {
    private static final Map<String, Double> VALID_CODES = Map.of(
            "TRAVEL10", 0.90,
            "SUMMER15", 0.85,
            "WELCOME20", 0.80
    );

    private String appliedCode;
    private double discountMultiplier = 1.0;

    public void setPromoCode(String code) {
        this.appliedCode = code != null ? code.trim().toUpperCase() : null;
        this.discountMultiplier = VALID_CODES.getOrDefault(this.appliedCode, 1.0);
    }

    @Override
    public PricingStrategyType getType() {
        return PricingStrategyType.PROMO_CODE;
    }

    @Override
    public double calculateMultiplier(Unit unit, LocalDate startDate, LocalDate endDate) {
        return discountMultiplier;
    }

    @Override public String getDescription() {
        return appliedCode != null && discountMultiplier < 1.0
                ? "Promo code applied: " + appliedCode + " (" + (int)((1-discountMultiplier)*100) + "% off)"
                : "No valid promo code applied";
    }
}
