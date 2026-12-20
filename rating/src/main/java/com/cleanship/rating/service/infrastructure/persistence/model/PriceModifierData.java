package com.cleanship.rating.service.infrastructure.persistence.model;

import com.cleanship.rating.core.model.modifier.PriceModifier;

public sealed interface PriceModifierData {
  public static PriceModifierData from(PriceModifier priceModifier) {
    return switch (priceModifier) {
      case com.cleanship.rating.core.model.modifier.FreeThresholdDiscount p ->
          new FreeThresholdDiscount(MoneyData.from(p.minDeclaredValue()));
      default -> throw new RuntimeException();
    };
  }

  public record FreeThresholdDiscount(MoneyData minDeclaredValue) implements PriceModifierData {}
}
