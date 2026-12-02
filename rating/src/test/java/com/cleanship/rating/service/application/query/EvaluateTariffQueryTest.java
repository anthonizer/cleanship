package com.cleanship.rating.service.application.query;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.cleanship.rating.core.model.location.Country;
import com.cleanship.rating.core.model.location.Location;
import com.cleanship.rating.core.model.money.Currency;
import com.cleanship.rating.core.model.money.Money;
import com.cleanship.rating.core.model.shipment.Parcel;
import com.cleanship.rating.core.model.shipment.Shipment;
import com.cleanship.rating.core.model.shipment.Weight;
import java.util.UUID;
import org.junit.jupiter.api.Test;

final class EvaluateTariffQueryTest {
  private static final UUID TARIFF_ID = UUID.fromString("01a238f5-40e1-75f4-83ab-56f15d6abf69");

  private static final UUID TENANT_ID = UUID.fromString("01a238f5-8e5c-72a9-bb13-b9127aa67282");

  private static final Shipment SHIPMENT =
      Shipment.of(
          Location.of(Country.of("FR")),
          Location.of(Country.of("FR")),
          Parcel.of(Weight.of(250)),
          Money.of(39_90, Currency.of("EUR")));

  @Test
  void should_store_tariff_id() {
    EvaluateTariffQuery query = EvaluateTariffQuery.of(TARIFF_ID, TENANT_ID, SHIPMENT);

    assertEquals(TARIFF_ID, query.tariffId());
  }

  @Test
  void should_store_tenant_id() {
    EvaluateTariffQuery query = EvaluateTariffQuery.of(TARIFF_ID, TENANT_ID, SHIPMENT);

    assertEquals(TENANT_ID, query.tenantId());
  }

  @Test
  void should_store_shipment() {
    EvaluateTariffQuery query = EvaluateTariffQuery.of(TARIFF_ID, TENANT_ID, SHIPMENT);

    assertEquals(SHIPMENT, query.shipment());
  }

  @Test
  void should_throw_exception_when_tariff_id_is_null() {
    assertThrows(
        NullPointerException.class, () -> EvaluateTariffQuery.of(null, TENANT_ID, SHIPMENT));
  }

  @Test
  void should_throw_exception_when_tenant_id_is_null() {
    assertThrows(
        NullPointerException.class, () -> EvaluateTariffQuery.of(TARIFF_ID, null, SHIPMENT));
  }

  @Test
  void should_throw_exception_when_shipment_is_null() {
    assertThrows(
        NullPointerException.class, () -> EvaluateTariffQuery.of(TARIFF_ID, TENANT_ID, null));
  }
}
