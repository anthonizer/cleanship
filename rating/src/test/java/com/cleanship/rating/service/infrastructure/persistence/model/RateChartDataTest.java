package com.cleanship.rating.service.infrastructure.persistence.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.cleanship.rating.core.model.constraint.ShipmentConstraint;
import com.cleanship.rating.core.model.location.Country;
import com.cleanship.rating.core.model.modifier.PriceModifier;
import com.cleanship.rating.core.model.money.Currency;
import com.cleanship.rating.core.model.money.Money;
import com.cleanship.rating.core.model.rate.Rate;
import com.cleanship.rating.core.model.rate.RateChart;
import com.cleanship.rating.core.model.shipment.Volume;
import com.cleanship.rating.core.model.shipment.Weight;
import com.cleanship.rating.core.model.zone.Subdivision;
import com.cleanship.rating.core.model.zone.SubdivisionName;
import com.cleanship.rating.core.model.zone.Zone;
import com.cleanship.rating.core.model.zone.ZoneName;
import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.json.JsonMapper;

final class RateChartDataTest {
  private static final JsonMapper JSON_MAPPER = JsonMapper.builder().build();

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

  @Test
  void should_create_from_domain() {
    RateChart domain =
        RateChart.of(
            Zone.of(
                ZoneName.of("France"),
                Set.of(Subdivision.of(SubdivisionName.of("France"), Country.of("FR")))),
            Set.of(
                Rate.flatWeight(Weight.of(1), Weight.of(499), Money.of(6_20, Currency.of("EUR")))),
            List.of(PriceModifier.flatSurcharge(Money.of(10_00, Currency.of("EUR")))),
            Set.of(ShipmentConstraint.volume(Volume.of(1), Volume.of(800))));

    RateChartData expected =
        new RateChartData(
            new ZoneData(
                "France",
                Set.of(new SubdivisionData("France", "FR", new PostalCodeSpecificationData.Any()))),
            Set.of(new RateData.FlatWeight(1, 499, new MoneyData(6_20, "EUR"))),
            List.of(new PriceModifierData.FlatSurcharge(new MoneyData(10_00, "EUR"))),
            Set.of(new ShipmentConstraintData.Volume(1, 800)));

    assertEquals(expected, RateChartData.from(domain));
  }

  @Test
  void should_throw_exception_when_create_from_null() {
    assertThrows(NullPointerException.class, () -> RateChartData.from(null));
  }

  @Test
  void should_transform_to_domain() {
    RateChart expected =
        RateChart.of(
            Zone.of(
                ZoneName.of("France"),
                Set.of(Subdivision.of(SubdivisionName.of("France"), Country.of("FR")))),
            Set.of(
                Rate.flatWeight(Weight.of(1), Weight.of(499), Money.of(6_20, Currency.of("EUR")))),
            List.of(PriceModifier.flatSurcharge(Money.of(10_00, Currency.of("EUR")))),
            Set.of(ShipmentConstraint.volume(Volume.of(1), Volume.of(800))));

    RateChartData data = RateChartData.from(expected);

    assertEquals(expected, data.toDomain());
  }

  @Test
  void should_round_trip_json() {
    RateChartData data = new RateChartData(ZONE, RATES, PRICE_MODIFIERS, SHIPMENT_CONSTRAINTS);

    String json = JSON_MAPPER.writeValueAsString(data);

    RateChartData deserialized = JSON_MAPPER.readValue(json, RateChartData.class);

    assertEquals(data, deserialized);
  }
}
