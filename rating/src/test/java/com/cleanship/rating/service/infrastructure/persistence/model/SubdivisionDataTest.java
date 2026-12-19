package com.cleanship.rating.service.infrastructure.persistence.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.cleanship.rating.core.model.location.Country;
import com.cleanship.rating.core.model.specification.PostalCodeSpecification;
import com.cleanship.rating.core.model.zone.Subdivision;
import com.cleanship.rating.core.model.zone.SubdivisionName;
import org.junit.jupiter.api.Test;

final class SubdivisionDataTest {
  private static final String NAME = "France";

  private static final String COUNTRY = "FR";

  private static final PostalCodeSpecificationData POSTAL_CODE_SPECIFICATION =
      new PostalCodeSpecificationData.Any();

  @Test
  void should_store_name() {
    SubdivisionData subdivision = new SubdivisionData(NAME, COUNTRY, POSTAL_CODE_SPECIFICATION);

    assertEquals(NAME, subdivision.name());
  }

  @Test
  void should_store_country() {
    SubdivisionData subdivision = new SubdivisionData(NAME, COUNTRY, POSTAL_CODE_SPECIFICATION);

    assertEquals(COUNTRY, subdivision.country());
  }

  @Test
  void should_store_postal_code_specification() {
    SubdivisionData subdivision = new SubdivisionData(NAME, COUNTRY, POSTAL_CODE_SPECIFICATION);

    assertEquals(POSTAL_CODE_SPECIFICATION, subdivision.postalCodeSpecification());
  }

  @Test
  void should_throw_exception_when_name_is_null() {
    assertThrows(
        NullPointerException.class,
        () -> new SubdivisionData(null, COUNTRY, POSTAL_CODE_SPECIFICATION));
  }

  @Test
  void should_throw_exception_when_country_is_null() {
    assertThrows(
        NullPointerException.class,
        () -> new SubdivisionData(NAME, null, POSTAL_CODE_SPECIFICATION));
  }

  @Test
  void should_throw_exception_when_postal_code_specification_is_null() {
    assertThrows(NullPointerException.class, () -> new SubdivisionData(NAME, COUNTRY, null));
  }

  @Test
  void should_create_from_domain() {
    Subdivision domain =
        Subdivision.of(
            SubdivisionName.of("France"), Country.of("FR"), PostalCodeSpecification.any());

    SubdivisionData expected =
        new SubdivisionData("France", "FR", new PostalCodeSpecificationData.Any());

    assertEquals(expected, SubdivisionData.from(domain));
  }

  @Test
  void should_throw_exception_when_create_from_null() {
    assertThrows(NullPointerException.class, () -> SubdivisionData.from(null));
  }

  @Test
  void should_transform_to_domain() {
    Subdivision expected = Subdivision.of(SubdivisionName.of("France"), Country.of("FR"));

    SubdivisionData data = SubdivisionData.from(expected);

    assertEquals(expected, data.toDomain());
  }
}
