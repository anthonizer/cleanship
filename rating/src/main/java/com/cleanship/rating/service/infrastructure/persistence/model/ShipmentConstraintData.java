package com.cleanship.rating.service.infrastructure.persistence.model;

import com.cleanship.rating.core.model.constraint.DeclaredValueConstraint;
import com.cleanship.rating.core.model.constraint.ShipmentConstraint;
import java.util.Objects;

public sealed interface ShipmentConstraintData {
  public static ShipmentConstraintData from(ShipmentConstraint shipmentConstraint) {
    Objects.requireNonNull(shipmentConstraint);

    return switch (shipmentConstraint) {
      case DeclaredValueConstraint s ->
          new DeclaredValue(MoneyData.from(s.minInclusive()), MoneyData.from(s.maxInclusive()));
      default -> throw new RuntimeException();
    };
  }

  ShipmentConstraint toDomain();

  public record DeclaredValue(MoneyData minInclusive, MoneyData maxInclusive)
      implements ShipmentConstraintData {
    public DeclaredValue {
      Objects.requireNonNull(minInclusive);
      Objects.requireNonNull(maxInclusive);
    }

    @Override
    public ShipmentConstraint toDomain() {
      return ShipmentConstraint.declaredValue(minInclusive.toDomain(), maxInclusive.toDomain());
    }
  }
}
