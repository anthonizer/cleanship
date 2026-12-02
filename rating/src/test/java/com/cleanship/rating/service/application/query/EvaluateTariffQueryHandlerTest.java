package com.cleanship.rating.service.application.query;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.cleanship.rating.core.model.location.Country;
import com.cleanship.rating.core.model.location.Location;
import com.cleanship.rating.core.model.money.Currency;
import com.cleanship.rating.core.model.money.Money;
import com.cleanship.rating.core.model.pricing.PriceBreakdown;
import com.cleanship.rating.core.model.rate.Rate;
import com.cleanship.rating.core.model.rate.RateBook;
import com.cleanship.rating.core.model.rate.RateChart;
import com.cleanship.rating.core.model.shipment.Parcel;
import com.cleanship.rating.core.model.shipment.Shipment;
import com.cleanship.rating.core.model.shipment.Weight;
import com.cleanship.rating.core.model.zone.Subdivision;
import com.cleanship.rating.core.model.zone.SubdivisionName;
import com.cleanship.rating.core.model.zone.Zone;
import com.cleanship.rating.core.model.zone.ZoneName;
import com.cleanship.rating.service.domain.exception.TariffNotFoundException;
import com.cleanship.rating.service.domain.model.Tariff;
import com.cleanship.rating.service.domain.model.TariffId;
import com.cleanship.rating.service.domain.model.TenantId;
import com.cleanship.rating.service.domain.model.Version;
import com.cleanship.rating.service.domain.repository.InMemoryTariffRepository;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import org.junit.jupiter.api.Test;

final class EvaluateTariffQueryHandlerTest {
  private final InMemoryTariffRepository tariffRepository = InMemoryTariffRepository.of();

  private static final Shipment SHIPMENT =
      Shipment.of(
          Location.of(Country.of("FR")),
          Location.of(Country.of("FR")),
          Parcel.of(Weight.of(250)),
          Money.of(39_90, Currency.of("EUR")));

  private static final RateBook RATE_BOOK =
      RateBook.of(
          Set.of(
              RateChart.of(
                  Zone.of(
                      ZoneName.of("France"),
                      Set.of(Subdivision.of(SubdivisionName.of("France"), Country.of("FR")))),
                  Set.of(
                      Rate.flatWeight(
                          Weight.of(1), Weight.of(499), Money.of(7_20, Currency.of("EUR")))))));

  @Test
  void should_throw_exception_when_tariff_repository_is_null() {
    assertThrows(NullPointerException.class, () -> EvaluateTariffQueryHandler.of(null));
  }

  @Test
  void should_handle_successfully() {
    UUID tariffId = UUID.fromString("01a23906-4300-744d-b07d-9936010690e0");

    UUID tenantId = UUID.fromString("01a23906-7dba-7491-bf3b-9f19815b1fbd");

    Tariff existing =
        Tariff.reconstitute(
            TariffId.of(tariffId), TenantId.of(tenantId), RATE_BOOK, Version.initial());

    InMemoryTariffRepository tariffRepository = InMemoryTariffRepository.of(Set.of(existing));

    EvaluateTariffQueryHandler handler = EvaluateTariffQueryHandler.of(tariffRepository);

    Optional<PriceBreakdown> expected =
        Optional.of(PriceBreakdown.of(Money.of(7_20, Currency.of("EUR"))));

    EvaluateTariffQuery query = EvaluateTariffQuery.of(tariffId, tenantId, SHIPMENT);

    assertEquals(expected, handler.handle(query));
  }

  @Test
  void should_throw_exception_when_handle_null_query() {
    EvaluateTariffQueryHandler handler = EvaluateTariffQueryHandler.of(tariffRepository);

    assertThrows(NullPointerException.class, () -> handler.handle(null));
  }

  @Test
  void should_throw_exception_when_tariff_not_found() {
    EvaluateTariffQuery query =
        EvaluateTariffQuery.of(
            UUID.fromString("01a23910-62b3-72e1-a74c-9bf5296bc1b3"),
            UUID.fromString("01a23910-95ae-7523-88ba-caaf715697d2"),
            SHIPMENT);

    EvaluateTariffQueryHandler handler = EvaluateTariffQueryHandler.of(tariffRepository);

    assertThrows(TariffNotFoundException.class, () -> handler.handle(query));
  }

  @Test
  void should_handle_empty_when_shipment_is_not_eligible() {
    UUID tariffId = UUID.fromString("01a23910-62b3-72e1-a74c-9bf5296bc1b3");
    UUID tenantId = UUID.fromString("01a23910-95ae-7523-88ba-caaf715697d2");

    EvaluateTariffQuery query =
        EvaluateTariffQuery.of(
            tariffId,
            tenantId,
            Shipment.of(
                Location.of(Country.of("FR")),
                Location.of(Country.of("FR")),
                Parcel.of(Weight.of(1_000)),
                Money.of(39_90, Currency.of("EUR"))));

    Tariff existing =
        Tariff.reconstitute(
            TariffId.of(tariffId), TenantId.of(tenantId), RATE_BOOK, Version.initial());

    InMemoryTariffRepository tariffRepository = InMemoryTariffRepository.of(Set.of(existing));

    EvaluateTariffQueryHandler handler = EvaluateTariffQueryHandler.of(tariffRepository);

    assertTrue(handler.handle(query).isEmpty());
  }
}
