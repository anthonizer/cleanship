package com.cleanship.rating.service.infrastructure.persistence.model;

import com.cleanship.rating.core.model.constraint.DeclaredValueConstraint;
import com.cleanship.rating.core.model.constraint.DimensionConstraint;
import com.cleanship.rating.core.model.constraint.ShipmentConstraint;
import com.cleanship.rating.core.model.constraint.VolumeConstraint;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import java.util.Objects;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY, property = "type")
@JsonSubTypes({
  @JsonSubTypes.Type(value = ShipmentConstraintData.DeclaredValue.class, name = "DECLARED_VALUE"),
  @JsonSubTypes.Type(value = ShipmentConstraintData.Volume.class, name = "VOLUME"),
  @JsonSubTypes.Type(value = ShipmentConstraintData.Dimension.class, name = "DIMENSION"),
})
public sealed interface ShipmentConstraintData {
  public static ShipmentConstraintData from(ShipmentConstraint shipmentConstraint) {
    Objects.requireNonNull(shipmentConstraint);

    return switch (shipmentConstraint) {
      case DeclaredValueConstraint s ->
          new DeclaredValue(MoneyData.from(s.minInclusive()), MoneyData.from(s.maxInclusive()));
      case VolumeConstraint s ->
          new Volume(s.minInclusive().cubicMillimeters(), s.maxInclusive().cubicMillimeters());
      case DimensionConstraint s ->
          new Dimension(DimensionData.from(s.minInclusive()), DimensionData.from(s.maxInclusive()));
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

  public record Volume(long minInclusiveCubicMillimeters, long maxInclusiveCubicMillimeters)
      implements ShipmentConstraintData {
    @Override
    public ShipmentConstraint toDomain() {
      return ShipmentConstraint.volume(
          com.cleanship.rating.core.model.shipment.Volume.of(minInclusiveCubicMillimeters),
          com.cleanship.rating.core.model.shipment.Volume.of(maxInclusiveCubicMillimeters));
    }
  }

  public record Dimension(DimensionData minInclusive, DimensionData maxInclusive)
      implements ShipmentConstraintData {
    public Dimension {
      Objects.requireNonNull(minInclusive);
      Objects.requireNonNull(maxInclusive);
    }

    @Override
    public ShipmentConstraint toDomain() {
      return ShipmentConstraint.dimension(minInclusive.toDomain(), maxInclusive.toDomain());
    }
  }
}
