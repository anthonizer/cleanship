package com.cleanship.rating.service.infrastructure.persistence.model;

import com.cleanship.rating.core.model.shipment.DefinedDimension;
import com.cleanship.rating.core.model.shipment.Side;
import java.util.Objects;

public record DimensionData(int lengthMillimeters, int widthMillimeters, int heightMillimeters) {
  public static DimensionData from(DefinedDimension dimension) {
    Objects.requireNonNull(dimension);

    return new DimensionData(
        dimension.length().millimeters(),
        dimension.width().millimeters(),
        dimension.height().millimeters());
  }

  public DefinedDimension toDomain() {
    return DefinedDimension.of(
        Side.of(lengthMillimeters), Side.of(widthMillimeters), Side.of(heightMillimeters));
  }
}
