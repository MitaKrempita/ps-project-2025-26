package org.raflab.adventures_service.strategy;

import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.stereotype.Component;

public interface PricingStrategy {
    Double calculatePrice(Double basePrice);
}

@Component
@RefreshScope
class HardDifficultyStrategy implements PricingStrategy {
    public Double calculatePrice(Double basePrice){
        return basePrice * 1.5; }
    }

@Component
@RefreshScope
class EasyDifficultyStrategy implements PricingStrategy {
    public Double calculatePrice(Double basePrice){
        return basePrice * 0.9; }
    }