package com.cleanship.rating.service.infrastructure.persistence.model;

import java.util.Objects;

public record SubdivisionData(
    String name, String country, PostalCodeSpecificationData postalCodeSpecification) {
  public SubdivisionData {
    Objects.requireNonNull(name);
    Objects.requireNonNull(country);
    Objects.requireNonNull(postalCodeSpecification);
  }
}
