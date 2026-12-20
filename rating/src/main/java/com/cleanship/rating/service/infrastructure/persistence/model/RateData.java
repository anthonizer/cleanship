package com.cleanship.rating.service.infrastructure.persistence.model;

import com.cleanship.rating.core.model.rate.FlatWeightRate;
import com.cleanship.rating.core.model.rate.Rate;
import com.cleanship.rating.core.model.shipment.Weight;
import java.util.Objects;

public sealed interface RateData {
  public static RateData from(Rate rate) {
    Objects.requireNonNull(rate);

    return switch (rate) {
      case FlatWeightRate r ->
          new FlatWeight(
              r.minInclusive().grams(), r.maxInclusive().grams(), MoneyData.from(r.price()));
    };
  }

  Rate toDomain();

  public record FlatWeight(int minInclusive, int maxInclusive, MoneyData price)
      implements RateData {
    public FlatWeight {
      Objects.requireNonNull(price);
    }

    @Override
    public Rate toDomain() {
      return Rate.flatWeight(Weight.of(minInclusive), Weight.of(maxInclusive), price.toDomain());
    }
  }
}
