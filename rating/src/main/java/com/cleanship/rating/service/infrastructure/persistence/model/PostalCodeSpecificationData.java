package com.cleanship.rating.service.infrastructure.persistence.model;

import java.util.Objects;

import com.cleanship.rating.core.model.specification.AnyPostalCodeSpecification;
import com.cleanship.rating.core.model.specification.PostalCodeSpecification;
import com.cleanship.rating.core.model.specification.StartsWithMatchingPostalCodeSpecification;

public sealed interface PostalCodeSpecificationData {
  public static PostalCodeSpecificationData from(PostalCodeSpecification postalCodeSpecification) {
    return switch (postalCodeSpecification) {
      case AnyPostalCodeSpecification _ -> new Any();
      case StartsWithMatchingPostalCodeSpecification s -> new StartsWith(s.prefix());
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

  record StartsWith(String prefix) implements PostalCodeSpecificationData {
    public StartsWith {
      Objects.requireNonNull(prefix);
    }

    @Override
    public PostalCodeSpecification toDomain() {
      return PostalCodeSpecification.startsWith(prefix);
    }
  }
}
