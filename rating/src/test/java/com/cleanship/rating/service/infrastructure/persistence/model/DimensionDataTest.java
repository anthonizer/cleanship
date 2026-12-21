package com.cleanship.rating.service.infrastructure.persistence.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.cleanship.rating.core.model.shipment.DefinedDimension;
import com.cleanship.rating.core.model.shipment.Side;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.json.JsonMapper;

final class DimensionDataTest {
  private static final JsonMapper JSON_MAPPER = JsonMapper.builder().build();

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

  @Test
  void should_round_trip_json() {
    DimensionData data = new DimensionData(3, 2, 1);

    String json = JSON_MAPPER.writeValueAsString(data);

    DimensionData deserialized = JSON_MAPPER.readValue(json, DimensionData.class);

    assertEquals(data, deserialized);
  }
}
