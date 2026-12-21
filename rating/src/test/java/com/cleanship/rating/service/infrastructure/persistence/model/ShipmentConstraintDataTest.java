package com.cleanship.rating.service.infrastructure.persistence.model;

import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

final class ShipmentConstraintDataTest {
  @Nested
  final class DeclaredValueTest {
    private static final MoneyData MIN_INCLUSIVE = new MoneyData(50_00, "EUR");

    private static final MoneyData MAX_INCLUSIVE = new MoneyData(100_00, "EUR");

    @Test
    void should_throw_exception_when_min_inclusive_is_null() {
      assertThrows(
          NullPointerException.class,
          () -> new ShipmentConstraintData.DeclaredValue(null, MAX_INCLUSIVE));
    }

    @Test
    void should_throw_exception_when_max_inclusive_is_null() {
      assertThrows(
          NullPointerException.class,
          () -> new ShipmentConstraintData.DeclaredValue(MIN_INCLUSIVE, null));
    }
  }
}
