package com.cleanship.rating.service.infrastructure.persistence.model;

import com.cleanship.rating.core.model.shipment.DefinedDimension;

public record DimensionData(int lengthMillimeters, int widthMillimeters, int heightMillimeters) {
  public static DimensionData from(DefinedDimension dimension) {
    return new DimensionData(
        dimension.length().millimeters(),
        dimension.width().millimeters(),
        dimension.height().millimeters());
  }
}
