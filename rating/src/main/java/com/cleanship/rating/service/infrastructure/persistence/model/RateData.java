package com.cleanship.rating.service.infrastructure.persistence.model;

import java.util.Objects;

public interface RateData {
  public record FlatWeight(int minInclusive, int maxInclusive, MoneyData price) {
    public FlatWeight {
      Objects.requireNonNull(price);
    }
  }
}
