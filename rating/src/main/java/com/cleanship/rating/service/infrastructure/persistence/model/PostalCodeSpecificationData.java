package com.cleanship.rating.service.infrastructure.persistence.model;

import com.cleanship.rating.core.model.specification.AnyPostalCodeSpecification;
import com.cleanship.rating.core.model.specification.PostalCodeSpecification;

public sealed interface PostalCodeSpecificationData {
  public static PostalCodeSpecificationData from(PostalCodeSpecification postalCodeSpecification) {
    return switch (postalCodeSpecification) {
      case AnyPostalCodeSpecification _ -> new Any();
      default -> throw new RuntimeException();
    };
  }

  PostalCodeSpecification toDomain();

  record Any() implements PostalCodeSpecificationData {
    @Override
    public PostalCodeSpecification toDomain() {
      return PostalCodeSpecification.any();
    }
  }
}
