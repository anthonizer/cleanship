package com.cleanship.rating.service.infrastructure.persistence.model;

import com.cleanship.rating.core.model.location.Country;
import com.cleanship.rating.core.model.zone.Subdivision;
import com.cleanship.rating.core.model.zone.SubdivisionName;
import java.util.Objects;

public record SubdivisionData(
    String name, String country, PostalCodeSpecificationData postalCodeSpecification) {
  public SubdivisionData {
    Objects.requireNonNull(name);
    Objects.requireNonNull(country);
    Objects.requireNonNull(postalCodeSpecification);
  }

  public static SubdivisionData from(Subdivision subdivision) {
    Objects.requireNonNull(subdivision);

    return new SubdivisionData(
        subdivision.name().value(),
        subdivision.country().code(),
        PostalCodeSpecificationData.from(subdivision.postalCodeSpecification()));
  }

  public Subdivision toDomain() {
    return Subdivision.of(
        SubdivisionName.of(name), Country.of(country), postalCodeSpecification.toDomain());
  }
}
