package com.cleanship.rating.service.infrastructure.persistence.model;

import com.cleanship.rating.core.model.zone.Subdivision;
import com.cleanship.rating.core.model.zone.Zone;
import com.cleanship.rating.core.model.zone.ZoneName;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public record ZoneData(String name, Set<SubdivisionData> subdivisions) {
  public ZoneData {
    Objects.requireNonNull(name);
    Objects.requireNonNull(subdivisions);

    subdivisions = Set.copyOf(subdivisions);
  }

  public static ZoneData from(Zone zone) {
    Objects.requireNonNull(zone);

    Set<SubdivisionData> subdivisions = HashSet.newHashSet(zone.subdivisions().size());

    for (Subdivision subdivision : zone.subdivisions()) {
      subdivisions.add(SubdivisionData.from(subdivision));
    }

    return new ZoneData(zone.name().value(), subdivisions);
  }

  public Zone toDomain() {
    Set<Subdivision> subdivisions = HashSet.newHashSet(this.subdivisions.size());

    for (SubdivisionData subdivision : this.subdivisions) {
      subdivisions.add(subdivision.toDomain());
    }

    return Zone.of(ZoneName.of(name), subdivisions);
  }
}
