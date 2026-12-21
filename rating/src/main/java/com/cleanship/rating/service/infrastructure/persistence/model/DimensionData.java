package com.cleanship.rating.service.infrastructure.persistence.model;

import com.cleanship.rating.core.model.shipment.DefinedDimension;
import java.util.Objects;

public record DimensionData(int lengthMillimeters, int widthMillimeters, int heightMillimeters) {
  public static DimensionData from(DefinedDimension dimension) {
    Objects.requireNonNull(dimension);

    return new DimensionData(
        dimension.length().millimeters(),
        dimension.width().millimeters(),
        dimension.height().millimeters());
  }
}
