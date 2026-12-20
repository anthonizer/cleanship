package com.cleanship.rating.service.infrastructure.persistence.model;

import com.cleanship.rating.core.model.rate.Rate;
import java.util.Objects;

public sealed interface RateData {
  Rate toDomain();

  public record FlatWeight(int minInclusive, int maxInclusive, MoneyData price)
      implements RateData {
    public FlatWeight {
      Objects.requireNonNull(price);
    }

    @Override
    public Rate toDomain() {
      // TODO Auto-generated method stub
      return null;
    }
  }
}
