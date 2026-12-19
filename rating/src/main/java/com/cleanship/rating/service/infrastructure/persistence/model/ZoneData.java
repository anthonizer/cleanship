package com.cleanship.rating.service.infrastructure.persistence.model;

import java.util.Objects;
import java.util.Set;

public record ZoneData(String name, Set<SubdivisionData> subdivisions) {
  public ZoneData {
    Objects.requireNonNull(name);
    Objects.requireNonNull(subdivisions);
  }
}
