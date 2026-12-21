package com.cleanship.rating.service.infrastructure.persistence.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.cleanship.rating.core.model.shipment.DefinedDimension;
import com.cleanship.rating.core.model.shipment.Side;
import org.junit.jupiter.api.Test;

final class DimensionDataTest {
  @Test
  void should_create_from_domain() {
    DefinedDimension domain = DefinedDimension.of(Side.of(3), Side.of(2), Side.of(1));

    DimensionData expected = new DimensionData(3, 2, 1);

    assertEquals(expected, DimensionData.from(domain));
  }

  @Test
  void should_throw_exception_when_create_from_null() {
    assertThrows(NullPointerException.class, () -> DimensionData.from(null));
  }

  @Test
  void should_transform_to_domain() {
    DefinedDimension expected = DefinedDimension.of(Side.of(3), Side.of(2), Side.of(1));

    DimensionData data = DimensionData.from(expected);

    assertEquals(expected, data.toDomain());
  }
}
