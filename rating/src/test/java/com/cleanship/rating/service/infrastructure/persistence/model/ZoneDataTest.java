package com.cleanship.rating.service.infrastructure.persistence.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.cleanship.rating.core.model.location.Country;
import com.cleanship.rating.core.model.specification.PostalCodeSpecification;
import com.cleanship.rating.core.model.zone.Subdivision;
import com.cleanship.rating.core.model.zone.SubdivisionName;
import com.cleanship.rating.core.model.zone.Zone;
import com.cleanship.rating.core.model.zone.ZoneName;
import java.util.Set;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.json.JsonMapper;

final class ZoneDataTest {
  private static final JsonMapper JSON_MAPPER = JsonMapper.builder().build();

  private static final String NAME = "France";

  private static final Set<SubdivisionData> SUBDIVISIONS =
      Set.of(new SubdivisionData("France", "FR", new PostalCodeSpecificationData.Any()));

  @Test
  void should_throw_exception_when_name_is_null() {
    assertThrows(NullPointerException.class, () -> new ZoneData(null, SUBDIVISIONS));
  }

  @Test
  void should_throw_exception_when_subdivisions_is_null() {
    assertThrows(NullPointerException.class, () -> new ZoneData(NAME, null));
  }

  @Test
  void should_create_from_domain() {
    Zone domain =
        Zone.of(
            ZoneName.of("France"),
            Set.of(
                Subdivision.of(
                    SubdivisionName.of("France"),
                    Country.of("FR"),
                    PostalCodeSpecification.any())));

    ZoneData expected =
        new ZoneData(
            "France",
            Set.of(new SubdivisionData("France", "FR", new PostalCodeSpecificationData.Any())));

    assertEquals(expected, ZoneData.from(domain));
  }

  @Test
  void should_throw_exception_when_create_from_null() {
    assertThrows(NullPointerException.class, () -> ZoneData.from(null));
  }

  @Test
  void should_transform_to_domain() {
    Zone expected =
        Zone.of(
            ZoneName.of("France"),
            Set.of(Subdivision.of(SubdivisionName.of("France"), Country.of("FR"))));

    ZoneData data = ZoneData.from(expected);

    assertEquals(expected, data.toDomain());
  }

  @Test
  void should_round_trip_json() {
    ZoneData data = new ZoneData(NAME, SUBDIVISIONS);

    String json = JSON_MAPPER.writeValueAsString(data);

    ZoneData deserialized = JSON_MAPPER.readValue(json, ZoneData.class);

    assertEquals(data, deserialized);
  }
}
