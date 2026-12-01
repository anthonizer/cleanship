package com.cleanship.rating.service.application.command;

import static org.junit.jupiter.api.Assertions.assertEquals;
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
import com.cleanship.rating.service.application.exception.TariffAlreadyExistsException;
import com.cleanship.rating.service.application.service.FakeClock;
import com.cleanship.rating.service.domain.model.Tariff;
import com.cleanship.rating.service.domain.model.TariffId;
import com.cleanship.rating.service.domain.model.TenantId;
import com.cleanship.rating.service.domain.model.Version;
import com.cleanship.rating.service.domain.repository.InMemoryTariffRepository;
import com.cleanship.rating.service.domain.repository.TariffRepository;
import java.time.Instant;
import java.util.Set;
import java.util.UUID;
import org.junit.jupiter.api.Test;

final class CreateTariffCommandHandlerTest {
  private final InMemoryTariffRepository tariffRepository = InMemoryTariffRepository.of();

  private static final FakeClock CLOCK = FakeClock.of(Instant.parse("2026-12-01T00:00:00Z"));

  @Test
  void should_throw_exception_when_tariff_repository_is_null() {
    assertThrows(NullPointerException.class, () -> CreateTariffCommandHandler.of(null, CLOCK));
  }

  @Test
  void should_throw_exception_when_clock_is_null() {
    assertThrows(
        NullPointerException.class, () -> CreateTariffCommandHandler.of(tariffRepository, null));
  }

  @Test
  void should_handle_successfully() {
    CreateTariffCommandHandler handler = CreateTariffCommandHandler.of(tariffRepository, CLOCK);

    CreateTariffCommand command =
        CreateTariffCommand.of(
            UUID.fromString("01a233b1-3838-70ff-9159-5ad44d7a7ed8"),
            UUID.fromString("01a233b1-746a-70c4-be54-4e5c004cfa65"),
            RateBook.of(
                Set.of(
                    RateChart.of(
                        Zone.of(
                            ZoneName.of("France"),
                            Set.of(Subdivision.of(SubdivisionName.of("France"), Country.of("FR")))),
                        Set.of(
                            Rate.flatWeight(
                                Weight.of(1),
                                Weight.of(999),
                                Money.of(6_50, Currency.of("EUR"))))))));

    Tariff expected =
        Tariff.create(
            TariffId.of(command.tariffId()),
            TenantId.of(command.tenantId()),
            command.rateBook(),
            CLOCK.now());

    handler.handle(command);

    Tariff actual = tariffRepository.get(expected.id(), expected.tenantId());

    assertEquals(expected.rateBook(), actual.rateBook());
    assertEquals(expected.version(), actual.version());
    assertEquals(expected.uncommittedEvents(), actual.uncommittedEvents());
  }

  @Test
  void should_throw_exception_when_handle_with_null_command() {
    CreateTariffCommandHandler handler = CreateTariffCommandHandler.of(tariffRepository, CLOCK);

    assertThrows(NullPointerException.class, () -> handler.handle(null));
  }

  @Test
  void should_be_idempotent() {
    CreateTariffCommandHandler handler = CreateTariffCommandHandler.of(tariffRepository, CLOCK);

    CreateTariffCommand command =
        CreateTariffCommand.of(
            UUID.fromString("01a233b1-3838-70ff-9159-5ad44d7a7ed8"),
            UUID.fromString("01a233b1-746a-70c4-be54-4e5c004cfa65"),
            RateBook.of(
                Set.of(
                    RateChart.of(
                        Zone.of(
                            ZoneName.of("France"),
                            Set.of(Subdivision.of(SubdivisionName.of("France"), Country.of("FR")))),
                        Set.of(
                            Rate.flatWeight(
                                Weight.of(1),
                                Weight.of(999),
                                Money.of(6_50, Currency.of("EUR"))))))));

    handler.handle(command);

    Tariff existing =
        tariffRepository.get(TariffId.of(command.tariffId()), TenantId.of(command.tenantId()));

    handler.handle(command);

    Tariff sameExisting =
        tariffRepository.get(TariffId.of(command.tariffId()), TenantId.of(command.tenantId()));

    assertSame(existing, sameExisting);
  }

  @Test
  void should_throw_exception_when_tariff_already_exists() {
    Tariff existingTariff =
        Tariff.reconstitute(
            TariffId.of(UUID.fromString("01a233b1-3838-70ff-9159-5ad44d7a7ed8")),
            TenantId.of(UUID.fromString("01a233b1-746a-70c4-be54-4e5c004cfa65")),
            RateBook.of(
                Set.of(
                    RateChart.of(
                        Zone.of(
                            ZoneName.of("France"),
                            Set.of(Subdivision.of(SubdivisionName.of("France"), Country.of("FR")))),
                        Set.of(
                            Rate.flatWeight(
                                Weight.of(1),
                                Weight.of(999),
                                Money.of(6_40, Currency.of("EUR"))))))),
            Version.of(2));

    TariffRepository tariffRepository = InMemoryTariffRepository.of(Set.of(existingTariff));

    CreateTariffCommandHandler handler = CreateTariffCommandHandler.of(tariffRepository, CLOCK);

    CreateTariffCommand command =
        CreateTariffCommand.of(
            UUID.fromString("01a233b1-3838-70ff-9159-5ad44d7a7ed8"),
            UUID.fromString("01a233b1-746a-70c4-be54-4e5c004cfa65"),
            RateBook.of(
                Set.of(
                    RateChart.of(
                        Zone.of(
                            ZoneName.of("France"),
                            Set.of(Subdivision.of(SubdivisionName.of("France"), Country.of("FR")))),
                        Set.of(
                            Rate.flatWeight(
                                Weight.of(1),
                                Weight.of(999),
                                Money.of(6_50, Currency.of("EUR"))))))));

    assertThrows(TariffAlreadyExistsException.class, () -> handler.handle(command));
  }
}
