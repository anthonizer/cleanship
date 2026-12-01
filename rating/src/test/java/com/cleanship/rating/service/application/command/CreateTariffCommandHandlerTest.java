package com.cleanship.rating.service.application.command;

import com.cleanship.rating.service.application.service.FakeClock;
import com.cleanship.rating.service.domain.repository.InMemoryTariffRepository;
import java.time.Instant;
import org.junit.jupiter.api.Test;

final class CreateTariffCommandHandlerTest {
  private static final InMemoryTariffRepository TARIFF_REPOSITORY = InMemoryTariffRepository.of();

  private static final FakeClock CLOCK = FakeClock.of(Instant.parse("2026-12-01T00:00:00Z"));

  @Test
  void should_handle_successfully() {
    CreateTariffCommandHandler handler = CreateTariffCommandHandler.of(TARIFF_REPOSITORY, CLOCK);
  }
}
