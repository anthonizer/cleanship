package com.cleanship.rating.service.application.command;

import static org.junit.jupiter.api.Assertions.assertThrows;

import com.cleanship.rating.service.application.service.FakeClock;
import com.cleanship.rating.service.domain.repository.InMemoryTariffRepository;
import java.time.Instant;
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
}
