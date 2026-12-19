package com.cleanship.rating.service.infrastructure.persistence.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Set;
import org.junit.jupiter.api.Test;

final class ZoneDataTest {
  private static final String NAME = "France";

  private static final Set<SubdivisionData> SUBDIVISIONS =
      Set.of(new SubdivisionData("France", "FR", new PostalCodeSpecificationData.Any()));

  @Test
  void should_store_name() {
    ZoneData zone = new ZoneData(NAME, SUBDIVISIONS);

    assertEquals(NAME, zone.name());
  }

  @Test
  void should_store_subdivisions() {
    ZoneData zone = new ZoneData(NAME, SUBDIVISIONS);

    assertEquals(SUBDIVISIONS, zone.subdivisions());
  }
}
