package org.raflab.adventures_service.strategy;

import org.springframework.stereotype.Component;

public interface PricingStrategy {
    Double calculatePrice(Double basePrice);
}

@Component
class HardDifficultyStrategy implements PricingStrategy {
    public Double calculatePrice(Double basePrice){
        return basePrice * 1.5; }
    }

@Component
class EasyDifficultyStrategy implements PricingStrategy {
    public Double calculatePrice(Double basePrice){
        return basePrice * 0.9; }
    }