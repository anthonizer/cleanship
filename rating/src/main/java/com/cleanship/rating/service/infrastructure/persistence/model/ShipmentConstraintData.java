package com.cleanship.rating.service.infrastructure.persistence.model;

import com.cleanship.rating.core.model.constraint.DeclaredValueConstraint;
import com.cleanship.rating.core.model.constraint.ShipmentConstraint;
import java.util.Objects;

public sealed interface ShipmentConstraintData {
  public static ShipmentConstraintData from(ShipmentConstraint shipmentConstraint) {
    return switch (shipmentConstraint) {
      case DeclaredValueConstraint s ->
          new DeclaredValue(MoneyData.from(s.minInclusive()), MoneyData.from(s.maxInclusive()));
      default -> throw new RuntimeException();
    };
  }

  public record DeclaredValue(MoneyData minInclusive, MoneyData maxInclusive)
      implements ShipmentConstraintData {
    public DeclaredValue {
      Objects.requireNonNull(minInclusive);
      Objects.requireNonNull(maxInclusive);
    }
  }
}
