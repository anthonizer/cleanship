package com.cleanship.rating.service.application.command;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.cleanship.rating.core.model.location.Country;
import com.cleanship.rating.core.model.money.Currency;
import com.cleanship.rating.core.model.money.Money;
import com.cleanship.rating.core.model.rate.Rate;
import com.cleanship.rating.core.model.rate.RateBook;
import com.cleanship.rating.core.model.rate.RateChart;
import com.cleanship.rating.core.model.shipment.Weight;
import com.cleanship.rating.core.model.zone.Subdivision;
import com.cleanship.rating.core.model.zone.SubdivisionName;
import com.cleanship.rating.core.model.zone.Zone;
import com.cleanship.rating.core.model.zone.ZoneName;
import java.util.Set;
import java.util.UUID;
import org.junit.jupiter.api.Test;

final class CreateTariffCommandTest {
  private static final UUID TARIFF_ID = UUID.fromString("01a23367-5cee-7567-950d-ae88fb0af34a");

  private static final UUID TENANT_ID = UUID.fromString("01a2336b-40a9-772a-b5d2-314ad4044d22");

  private static final RateBook RATE_BOOK =
      RateBook.of(
          Set.of(
              RateChart.of(
                  Zone.of(
                      ZoneName.of("France"),
                      Set.of(Subdivision.of(SubdivisionName.of("France"), Country.of("FR")))),
                  Set.of(
                      Rate.flatWeight(
                          Weight.of(250), Weight.of(999), Money.of(6_50, Currency.of("EUR")))))));

  @Test
  void should_store_tariff_id() {
    CreateTariffCommand command = CreateTariffCommand.of(TARIFF_ID, TENANT_ID, RATE_BOOK);

    assertEquals(TARIFF_ID, command.tariffId());
  }

  @Test
  void should_store_tenant_id() {
    CreateTariffCommand command = CreateTariffCommand.of(TARIFF_ID, TENANT_ID, RATE_BOOK);

    assertEquals(TENANT_ID, command.tenantId());
  }

  @Test
  void should_store_rate_book() {
    CreateTariffCommand command = CreateTariffCommand.of(TARIFF_ID, TENANT_ID, RATE_BOOK);

    assertEquals(RATE_BOOK, command.rateBook());
  }

  @Test
  void should_throw_exception_when_tariff_id_is_null() {
    assertThrows(
        NullPointerException.class, () -> CreateTariffCommand.of(null, TENANT_ID, RATE_BOOK));
  }

  @Test
  void should_throw_exception_when_tenant_id_is_null() {
    assertThrows(
        NullPointerException.class, () -> CreateTariffCommand.of(TARIFF_ID, null, RATE_BOOK));
  }

  @Test
  void should_throw_exception_when_rate_book_is_null() {
    assertThrows(
        NullPointerException.class, () -> CreateTariffCommand.of(TARIFF_ID, TENANT_ID, null));
  }
}
