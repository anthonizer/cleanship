package com.cleanship.rating.service.infrastructure.persistence.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.cleanship.rating.core.model.modifier.PriceModifier;
import com.cleanship.rating.core.model.money.Currency;
import com.cleanship.rating.core.model.money.Money;
import com.cleanship.rating.core.model.money.Percentage;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.json.JsonMapper;

final class PriceModifierDataTest {
  private static final JsonMapper JSON_MAPPER = JsonMapper.builder().build();

  private static void assertJsonRoundTrip(PriceModifierData data) {
    String json = JSON_MAPPER.writeValueAsString(data);

    PriceModifierData deserialized = JSON_MAPPER.readValue(json, PriceModifierData.class);

    assertEquals(data, deserialized);
  }

  @Test
  void should_throw_exception_when_create_from_null() {
    assertThrows(NullPointerException.class, () -> PriceModifierData.from(null));
  }

  @Nested
  final class FreeThresholdDiscountTest {
    @Test
    void should_throw_exception_when_min_declared_value_is_null() {
      assertThrows(
          NullPointerException.class, () -> new PriceModifierData.FreeThresholdDiscount(null));
    }

    @Test
    void should_create_from_domain() {
      PriceModifier domain =
          PriceModifier.freeThresholdDiscount(Money.of(10_00, Currency.of("EUR")));

      PriceModifierData.FreeThresholdDiscount expected =
          new PriceModifierData.FreeThresholdDiscount(new MoneyData(10_00, "EUR"));

      assertEquals(expected, PriceModifierData.from(domain));
    }

    @Test
    void should_transform_to_domain() {
      PriceModifier expected =
          PriceModifier.freeThresholdDiscount(Money.of(10_00, Currency.of("EUR")));

      PriceModifierData data = PriceModifierData.from(expected);

      assertEquals(expected, data.toDomain());
    }

    @Test
    void should_round_trip_json() {
      assertJsonRoundTrip(new PriceModifierData.FreeThresholdDiscount(new MoneyData(10_00, "EUR")));
    }
  }

  @Nested
  final class FlatSurchargeTest {
    @Test
    void should_throw_exception_when_amount_is_null() {
      assertThrows(NullPointerException.class, () -> new PriceModifierData.FlatSurcharge(null));
    }

    @Test
    void should_create_from_domain() {
      PriceModifier domain = PriceModifier.flatSurcharge(Money.of(10_00, Currency.of("EUR")));

      PriceModifierData.FlatSurcharge expected =
          new PriceModifierData.FlatSurcharge(new MoneyData(10_00, "EUR"));

      assertEquals(expected, PriceModifierData.from(domain));
    }

    @Test
    void should_transform_to_domain() {
      PriceModifier expected = PriceModifier.flatSurcharge(Money.of(10_00, Currency.of("EUR")));

      PriceModifierData data = PriceModifierData.from(expected);

      assertEquals(expected, data.toDomain());
    }

    @Test
    void should_round_trip_json() {
      assertJsonRoundTrip(new PriceModifierData.FlatSurcharge(new MoneyData(10_00, "EUR")));
    }
  }

  @Nested
  final class PercentageSurchargeTest {
    @Test
    void should_create_from_domain() {
      PriceModifier domain = PriceModifier.percentageSurcharge(Percentage.of(20_000));

      PriceModifierData.PercentageSurcharge expected =
          new PriceModifierData.PercentageSurcharge(20_000);

      assertEquals(expected, PriceModifierData.from(domain));
    }

    @Test
    void should_transform_to_domain() {
      PriceModifier expected = PriceModifier.percentageSurcharge(Percentage.of(20_000));

      PriceModifierData data = PriceModifierData.from(expected);

      assertEquals(expected, data.toDomain());
    }

    @Test
    void should_round_trip_json() {
      assertJsonRoundTrip(new PriceModifierData.PercentageSurcharge(20_000));
    }
  }
}
