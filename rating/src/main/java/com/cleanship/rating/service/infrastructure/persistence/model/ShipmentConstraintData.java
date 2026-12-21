package com.cleanship.rating.service.infrastructure.persistence.model;

import java.util.Objects;

public sealed interface ShipmentConstraintData {
  public record DeclaredValue(MoneyData minInclusive, MoneyData maxInclusive)
      implements ShipmentConstraintData {
    public DeclaredValue {
      Objects.requireNonNull(minInclusive);
      Objects.requireNonNull(maxInclusive);
    }
  }
}
