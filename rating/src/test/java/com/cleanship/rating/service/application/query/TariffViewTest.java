package com.cleanship.rating.service.application.query;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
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

final class TariffViewTest {
  private static final UUID TARIFF_ID = UUID.fromString("01a23dc8-65dd-726d-a5e3-02342df33c55");

  private static final UUID TENANT_ID = UUID.fromString("01a23dc8-bcaa-77ae-84f0-14bef3ece21c");

  private static final RateBook RATE_BOOK =
      RateBook.of(
          Set.of(
              RateChart.of(
                  Zone.of(
                      ZoneName.of("France"),
                      Set.of(Subdivision.of(SubdivisionName.of("France"), Country.of("FR")))),
                  Set.of(
                      Rate.flatWeight(
                          Weight.of(1), Weight.of(499), Money.of(6_20, Currency.of("EUR")))))));

  private static final int VERSION = 2;

  @Test
  void should_store_tariff_id() {
    TariffView tariffView = TariffView.of(TARIFF_ID, TENANT_ID, RATE_BOOK, VERSION);

    assertEquals(TARIFF_ID, tariffView.tariffId());
  }

  @Test
  void should_store_tenant_id() {
    TariffView tariffView = TariffView.of(TARIFF_ID, TENANT_ID, RATE_BOOK, VERSION);

    assertEquals(TENANT_ID, tariffView.tenantId());
  }

  @Test
  void should_store_rate_book() {
    TariffView tariffView = TariffView.of(TARIFF_ID, TENANT_ID, RATE_BOOK, VERSION);

    assertEquals(RATE_BOOK, tariffView.rateBook());
  }

  @Test
  void should_store_version() {
    TariffView tariffView = TariffView.of(TARIFF_ID, TENANT_ID, RATE_BOOK, VERSION);

    assertEquals(VERSION, tariffView.version());
  }

  @Test
  void should_throw_exception_when_tariff_id_is_null() {
    assertThrows(
        NullPointerException.class, () -> TariffView.of(null, TENANT_ID, RATE_BOOK, VERSION));
  }

  @Test
  void should_throw_exception_when_tenant_id_is_null() {
    assertThrows(
        NullPointerException.class, () -> TariffView.of(TARIFF_ID, null, RATE_BOOK, VERSION));
  }

  @Test
  void should_throw_exception_when_rate_book_is_null() {
    assertThrows(
        NullPointerException.class, () -> TariffView.of(TARIFF_ID, TENANT_ID, null, VERSION));
  }

  @Test
  void should_update_with_rate_book() {
    RateBook newRateBook =
        RateBook.of(
            Set.of(
                RateChart.of(
                    Zone.of(
                        ZoneName.of("France"),
                        Set.of(Subdivision.of(SubdivisionName.of("France"), Country.of("FR")))),
                    Set.of(
                        Rate.flatWeight(
                            Weight.of(1), Weight.of(499), Money.of(7_20, Currency.of("EUR")))))));

    TariffView tariffView = TariffView.of(TARIFF_ID, TENANT_ID, RATE_BOOK, VERSION);

    TariffView updatedTariffView = tariffView.withRateBook(newRateBook);

    assertNotSame(tariffView, updatedTariffView);

    assertEquals(newRateBook, updatedTariffView.rateBook());
  }

  @Test
  void should_throw_exception_when_update_with_null_rate_book() {
    TariffView tariffView = TariffView.of(TARIFF_ID, TENANT_ID, RATE_BOOK, VERSION);

    assertThrows(NullPointerException.class, () -> tariffView.withRateBook(null));
  }

  @Test
  void should_update_with_version() {
    int newVersion = 4;

    TariffView tariffView = TariffView.of(TARIFF_ID, TENANT_ID, RATE_BOOK, VERSION);

    TariffView updatedTariffView = tariffView.withVersion(newVersion);

    assertNotSame(tariffView, updatedTariffView);

    assertEquals(newVersion, updatedTariffView.version());
  }
}
