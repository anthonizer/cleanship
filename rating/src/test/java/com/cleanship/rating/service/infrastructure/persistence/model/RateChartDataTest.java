package com.cleanship.rating.service.infrastructure.persistence.model;

import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.Test;

final class RateChartDataTest {
  private static final ZoneData ZONE =
      new ZoneData(
          "France",
          Set.of(new SubdivisionData("France", "FR", new PostalCodeSpecificationData.Any())));

  private static final Set<RateData> RATES =
      Set.of(new RateData.FlatWeight(1, 499, new MoneyData(6_20, "EUR")));

  private static final List<PriceModifierData> PRICE_MODIFIERS =
      List.of(new PriceModifierData.FlatSurcharge(new MoneyData(10_00, "EUR")));

  private static final Set<ShipmentConstraintData> SHIPMENT_CONSTRAINTS =
      Set.of(new ShipmentConstraintData.Volume(1, 800));

  @Test
  void should_throw_exception_when_zone_is_null() {
    assertThrows(
        NullPointerException.class,
        () -> new RateChartData(null, RATES, PRICE_MODIFIERS, SHIPMENT_CONSTRAINTS));
  }

  @Test
  void should_throw_exception_when_rates_is_null() {
    assertThrows(
        NullPointerException.class,
        () -> new RateChartData(ZONE, null, PRICE_MODIFIERS, SHIPMENT_CONSTRAINTS));
  }

  @Test
  void should_throw_exception_when_price_modifiers_is_null() {
    assertThrows(
        NullPointerException.class,
        () -> new RateChartData(ZONE, RATES, null, SHIPMENT_CONSTRAINTS));
  }

  @Test
  void should_throw_exception_when_shipment_constraints_is_null() {
    assertThrows(
        NullPointerException.class, () -> new RateChartData(ZONE, RATES, PRICE_MODIFIERS, null));
  }
}
