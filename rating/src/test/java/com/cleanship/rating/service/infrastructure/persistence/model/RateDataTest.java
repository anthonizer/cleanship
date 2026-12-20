package com.cleanship.rating.service.infrastructure.persistence.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.cleanship.rating.core.model.money.Currency;
import com.cleanship.rating.core.model.money.Money;
import com.cleanship.rating.core.model.rate.Rate;
import com.cleanship.rating.core.model.shipment.Weight;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.json.JsonMapper;

final class RateDataTest {
  private static final JsonMapper JSON_MAPPER = JsonMapper.builder().build();

  private static void assertJsonRoundTrip(RateData data) {
    String json = JSON_MAPPER.writeValueAsString(data);

    RateData deserialized = JSON_MAPPER.readValue(json, RateData.class);

    assertEquals(data, deserialized);
  }

  @Test
  void should_throw_exception_when_create_from_null() {
    assertThrows(NullPointerException.class, () -> RateData.from(null));
  }

  @Nested
  final class FlatWeightTest {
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

    @Test
    void should_create_from_domain() {
      Rate domain =
          Rate.flatWeight(Weight.of(1), Weight.of(499), Money.of(6_20, Currency.of("EUR")));

      RateData.FlatWeight expected = new RateData.FlatWeight(1, 499, new MoneyData(6_20, "EUR"));

      assertEquals(expected, RateData.from(domain));
    }

    @Test
    void should_transform_to_domain() {
      Rate expected =
          Rate.flatWeight(Weight.of(1), Weight.of(499), Money.of(6_20, Currency.of("EUR")));

      RateData data = RateData.from(expected);

      assertEquals(expected, data.toDomain());
    }

    @Test
    void should_round_trip_json() {
      assertJsonRoundTrip(new RateData.FlatWeight(MIN_INCLUSIVE, MAX_INCLUSIVE, PRICE));
    }
  }
}
