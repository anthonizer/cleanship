package com.cleanship.rating.service.infrastructure.persistence.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.cleanship.rating.core.model.constraint.ShipmentConstraint;
import com.cleanship.rating.core.model.money.Currency;
import com.cleanship.rating.core.model.money.Money;
import com.cleanship.rating.core.model.shipment.DefinedDimension;
import com.cleanship.rating.core.model.shipment.Side;
import com.cleanship.rating.core.model.shipment.Volume;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.json.JsonMapper;

final class ShipmentConstraintDataTest {
  private static final JsonMapper JSON_MAPPER = JsonMapper.builder().build();

  private static void assertJsonRoundTrip(ShipmentConstraintData data) {
    String json = JSON_MAPPER.writeValueAsString(data);

    ShipmentConstraintData deserialized = JSON_MAPPER.readValue(json, ShipmentConstraintData.class);

    assertEquals(data, deserialized);
  }

  @Test
  void should_throw_exception_when_create_from_null() {
    assertThrows(NullPointerException.class, () -> ShipmentConstraintData.from(null));
  }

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

    @Test
    void should_create_from_domain() {
      ShipmentConstraint domain =
          ShipmentConstraint.declaredValue(
              Money.of(50_00, Currency.of("EUR")), Money.of(100_00, Currency.of("EUR")));

      ShipmentConstraintData.DeclaredValue expected =
          new ShipmentConstraintData.DeclaredValue(
              new MoneyData(50_00, "EUR"), new MoneyData(100_00, "EUR"));

      assertEquals(expected, ShipmentConstraintData.from(domain));
    }

    @Test
    void should_transform_to_domain() {
      ShipmentConstraint expected =
          ShipmentConstraint.declaredValue(
              Money.of(50_00, Currency.of("EUR")), Money.of(100_00, Currency.of("EUR")));

      ShipmentConstraintData data = ShipmentConstraintData.from(expected);

      assertEquals(expected, data.toDomain());
    }

    @Test
    void should_round_trip_json() {
      assertJsonRoundTrip(
          new ShipmentConstraintData.DeclaredValue(
              new MoneyData(50_00, "EUR"), new MoneyData(100_00, "EUR")));
    }
  }

  @Nested
  final class VolumeTest {
    @Test
    void should_create_from_domain() {
      ShipmentConstraint domain = ShipmentConstraint.volume(Volume.of(200), Volume.of(800));

      ShipmentConstraintData expected = new ShipmentConstraintData.Volume(200, 800);

      assertEquals(expected, ShipmentConstraintData.from(domain));
    }

    @Test
    void should_transform_to_domain() {
      ShipmentConstraint expected = ShipmentConstraint.volume(Volume.of(200), Volume.of(800));

      ShipmentConstraintData data = ShipmentConstraintData.from(expected);

      assertEquals(expected, data.toDomain());
    }

    @Test
    void should_round_trip_json() {
      assertJsonRoundTrip(new ShipmentConstraintData.Volume(200, 800));
    }
  }

  @Nested
  final class DimensionTest {
    private static final DimensionData MIN_INCLUSIVE = new DimensionData(3, 2, 1);

    private static final DimensionData MAX_INCLUSIVE = new DimensionData(6, 5, 4);

    @Test
    void should_throw_exception_when_min_inclusive_is_null() {
      assertThrows(
          NullPointerException.class,
          () -> new ShipmentConstraintData.Dimension(null, MAX_INCLUSIVE));
    }

    @Test
    void should_throw_exception_when_max_inclusive_is_null() {
      assertThrows(
          NullPointerException.class,
          () -> new ShipmentConstraintData.Dimension(MIN_INCLUSIVE, null));
    }

    @Test
    void should_create_from_domain() {
      ShipmentConstraint domain =
          ShipmentConstraint.dimension(
              DefinedDimension.of(Side.of(3), Side.of(2), Side.of(1)),
              DefinedDimension.of(Side.of(6), Side.of(5), Side.of(4)));

      ShipmentConstraintData.Dimension expected =
          new ShipmentConstraintData.Dimension(
              new DimensionData(3, 2, 1), new DimensionData(6, 5, 4));

      assertEquals(expected, ShipmentConstraintData.from(domain));
    }

    @Test
    void should_transform_to_domain() {
      ShipmentConstraint expected =
          ShipmentConstraint.dimension(
              DefinedDimension.of(Side.of(3), Side.of(2), Side.of(1)),
              DefinedDimension.of(Side.of(6), Side.of(5), Side.of(4)));

      ShipmentConstraintData data = ShipmentConstraintData.from(expected);

      assertEquals(expected, data.toDomain());
    }

    @Test
    void should_round_trip_json() {
      assertJsonRoundTrip(
          new ShipmentConstraintData.Dimension(
              new DimensionData(3, 2, 1), new DimensionData(6, 5, 4)));
    }
  }
}
