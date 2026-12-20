package com.cleanship.rating.service.infrastructure.persistence.model;

import com.cleanship.rating.core.model.modifier.PriceModifier;
import com.cleanship.rating.core.model.money.Currency;
import com.cleanship.rating.core.model.money.Money;
import com.cleanship.rating.core.model.money.Percentage;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import java.util.Objects;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY, property = "type")
@JsonSubTypes({
  @JsonSubTypes.Type(
      value = PriceModifierData.FreeThresholdDiscount.class,
      name = "FREE_THRESHOLD_DISCOUNT"),
  @JsonSubTypes.Type(value = PriceModifierData.FlatSurcharge.class, name = "FLAT_SURCHARGE"),
  @JsonSubTypes.Type(
      value = PriceModifierData.PercentageSurcharge.class,
      name = "PERCENTAGE_SURCHARGE")
})
public sealed interface PriceModifierData {
  public static PriceModifierData from(PriceModifier priceModifier) {
    Objects.requireNonNull(priceModifier);

    return switch (priceModifier) {
      case com.cleanship.rating.core.model.modifier.FreeThresholdDiscount p ->
          new FreeThresholdDiscount(MoneyData.from(p.minDeclaredValue()));
      case com.cleanship.rating.core.model.modifier.FlatSurcharge p ->
          new FlatSurcharge(MoneyData.from(p.amount()));
      case com.cleanship.rating.core.model.modifier.PercentageSurcharge p ->
          new PercentageSurcharge(p.percentage().valueInMilliPercent());
      default -> throw new RuntimeException();
    };
  }

  PriceModifier toDomain();

  public record FreeThresholdDiscount(MoneyData minDeclaredValue) implements PriceModifierData {
    public FreeThresholdDiscount {
      Objects.requireNonNull(minDeclaredValue);
    }

    @Override
    public PriceModifier toDomain() {
      return PriceModifier.freeThresholdDiscount(
          Money.of(minDeclaredValue.cents(), Currency.of(minDeclaredValue.currency())));
    }
  }

  public record FlatSurcharge(MoneyData amount) implements PriceModifierData {
    public FlatSurcharge {
      Objects.requireNonNull(amount);
    }

    @Override
    public PriceModifier toDomain() {
      return PriceModifier.flatSurcharge(Money.of(amount.cents(), Currency.of(amount.currency())));
    }
  }

  public record PercentageSurcharge(int percentageInMilliPercent) implements PriceModifierData {
    @Override
    public PriceModifier toDomain() {
      return PriceModifier.percentageSurcharge(Percentage.of(percentageInMilliPercent));
    }
  }
}
