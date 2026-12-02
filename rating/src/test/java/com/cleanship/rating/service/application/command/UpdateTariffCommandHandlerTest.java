package com.cleanship.rating.service.application.command;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertSame;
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
import com.cleanship.rating.service.application.service.FakeClock;
import com.cleanship.rating.service.domain.model.Tariff;
import com.cleanship.rating.service.domain.model.TariffId;
import com.cleanship.rating.service.domain.model.TenantId;
import com.cleanship.rating.service.domain.model.Version;
import com.cleanship.rating.service.domain.repository.InMemoryTariffRepository;
import java.time.Instant;
import java.util.Set;
import java.util.UUID;
import org.junit.jupiter.api.Test;

final class UpdateTariffCommandHandlerTest {
  private InMemoryTariffRepository tariffRepository = InMemoryTariffRepository.of();

  private static final FakeClock CLOCK = FakeClock.of(Instant.parse("2026-12-02T00:00:00Z"));

  @Test
  void should_throw_exception_when_tariff_repository_is_null() {
    assertThrows(NullPointerException.class, () -> UpdateTariffCommandHandler.of(null, CLOCK));
  }

  @Test
  void should_throw_exception_when_clock_is_null() {
    assertThrows(
        NullPointerException.class, () -> UpdateTariffCommandHandler.of(tariffRepository, null));
  }

  @Test
  void should_handle_successfully() {
    UUID tariffId = UUID.fromString("01a238c4-abca-779d-a0de-8f3d8a28fc93");

    UUID tenantId = UUID.fromString("01a238c4-e10c-75ec-ae2e-63a1e128f148");

    Tariff existing =
        Tariff.reconstitute(
            TariffId.of(tariffId),
            TenantId.of(tenantId),
            RateBook.of(
                Set.of(
                    RateChart.of(
                        Zone.of(
                            ZoneName.of("France"),
                            Set.of(Subdivision.of(SubdivisionName.of("France"), Country.of("FR")))),
                        Set.of(
                            Rate.flatWeight(
                                Weight.of(1),
                                Weight.of(499),
                                Money.of(7_20, Currency.of("EUR"))))))),
            Version.initial());

    InMemoryTariffRepository tariffRepository = InMemoryTariffRepository.of(Set.of(existing));

    UpdateTariffCommandHandler handler = UpdateTariffCommandHandler.of(tariffRepository, CLOCK);

    RateBook updatedRateBook =
        RateBook.of(
            Set.of(
                RateChart.of(
                    Zone.of(
                        ZoneName.of("France"),
                        Set.of(Subdivision.of(SubdivisionName.of("France"), Country.of("FR")))),
                    Set.of(
                        Rate.flatWeight(
                            Weight.of(1), Weight.of(499), Money.of(7_00, Currency.of("EUR")))))));

    UpdateTariffCommand command = UpdateTariffCommand.of(tariffId, tenantId, updatedRateBook);

    Tariff expected = existing.update(updatedRateBook, CLOCK.now());

    handler.handle(command);

    Tariff updatedTariff = tariffRepository.get(TariffId.of(tariffId), TenantId.of(tenantId));

    assertNotSame(existing, updatedTariff);

    assertEquals(expected.rateBook(), updatedTariff.rateBook());
    assertEquals(expected.version(), updatedTariff.version());
    assertEquals(expected.uncommittedEvents(), updatedTariff.uncommittedEvents());
  }

  @Test
  void should_throw_exception_when_command_is_null() {
    UpdateTariffCommandHandler handler = UpdateTariffCommandHandler.of(tariffRepository, CLOCK);

    assertThrows(NullPointerException.class, () -> handler.handle(null));
  }

  @Test
  void should_be_idempotent() {
    UUID tariffId = UUID.fromString("01a238d1-c1f7-767c-94c9-409659c2ab90");

    UUID tenantId = UUID.fromString("01a238d1-df86-72be-a451-b84396159928");

    Tariff existing =
        Tariff.reconstitute(
            TariffId.of(tariffId),
            TenantId.of(tenantId),
            RateBook.of(
                Set.of(
                    RateChart.of(
                        Zone.of(
                            ZoneName.of("France"),
                            Set.of(Subdivision.of(SubdivisionName.of("France"), Country.of("FR")))),
                        Set.of(
                            Rate.flatWeight(
                                Weight.of(1),
                                Weight.of(499),
                                Money.of(7_20, Currency.of("EUR"))))))),
            Version.initial());

    InMemoryTariffRepository tariffRepository = InMemoryTariffRepository.of(Set.of(existing));

    UpdateTariffCommandHandler handler = UpdateTariffCommandHandler.of(tariffRepository, CLOCK);

    UpdateTariffCommand command = UpdateTariffCommand.of(tariffId, tenantId, existing.rateBook());

    handler.handle(command);

    Tariff updatedTariff = tariffRepository.get(TariffId.of(tariffId), TenantId.of(tenantId));

    assertSame(existing, updatedTariff);
  }
}
