package com.cleanship.rating.service.infrastructure.persistence.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

final class RateDataTest {
  @Nested
  final class FlatWeightRateDataTest {
    private static final int MIN_INCLUSIVE = 1;

    private static final int MAX_INCLUSIVE = 499;

    private static final MoneyData PRICE = new MoneyData(6_20, "EUR");

    @Test
    void should_store_min_inclusive() {
      RateData.FlatWeight flatWeightRate =
          new RateData.FlatWeight(MIN_INCLUSIVE, MAX_INCLUSIVE, PRICE);

      assertEquals(MIN_INCLUSIVE, flatWeightRate.minInclusive());
    }

    @Test
    void should_store_max_inclusive() {
      RateData.FlatWeight flatWeightRate =
          new RateData.FlatWeight(MIN_INCLUSIVE, MAX_INCLUSIVE, PRICE);

      assertEquals(MAX_INCLUSIVE, flatWeightRate.maxInclusive());
    }

    @Test
    void should_store_price() {
      RateData.FlatWeight flatWeightRate =
          new RateData.FlatWeight(MIN_INCLUSIVE, MAX_INCLUSIVE, PRICE);

      assertEquals(PRICE, flatWeightRate.price());
    }

    @Test
    void should_throw_exception_when_price_is_null() {
      assertThrows(
          NullPointerException.class,
          () -> new RateData.FlatWeight(MIN_INCLUSIVE, MAX_INCLUSIVE, null));
    }
  }
}
