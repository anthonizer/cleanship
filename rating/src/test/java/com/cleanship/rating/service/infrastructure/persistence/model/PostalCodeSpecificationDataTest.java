package com.cleanship.rating.service.infrastructure.persistence.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.cleanship.rating.core.model.specification.PostalCodeSpecification;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

final class PostalCodeSpecificationDataTest {
  @Nested
  final class AnyTest {
    @Test
    void should_create_from_domain() {
      PostalCodeSpecification domain = PostalCodeSpecification.any();

      PostalCodeSpecificationData.Any expected = new PostalCodeSpecificationData.Any();

      assertEquals(expected, PostalCodeSpecificationData.from(domain));
    }
  }
}
