package com.cleanship.rating.service.application.command;

import com.cleanship.rating.service.application.exception.TariffAlreadyExistsException;
import com.cleanship.rating.service.application.service.Clock;
import com.cleanship.rating.service.domain.model.Tariff;
import com.cleanship.rating.service.domain.model.TariffId;
import com.cleanship.rating.service.domain.model.TenantId;
import com.cleanship.rating.service.domain.repository.TariffRepository;
import java.util.Objects;
import java.util.Optional;

public final class CreateTariffCommandHandler {
  private final TariffRepository tariffRepository;

  private final Clock clock;

  private CreateTariffCommandHandler(TariffRepository tariffRepository, Clock clock) {
    Objects.requireNonNull(tariffRepository);
    Objects.requireNonNull(clock);

    this.tariffRepository = tariffRepository;

    this.clock = clock;
  }

  public static CreateTariffCommandHandler of(TariffRepository tariffRepository, Clock clock) {
    return new CreateTariffCommandHandler(tariffRepository, clock);
  }

  public void handle(CreateTariffCommand command) {
    Objects.requireNonNull(command);

    TariffId tariffId = TariffId.of(command.tariffId());

    TenantId tenantId = TenantId.of(command.tenantId());

    Optional<Tariff> existing = tariffRepository.find(tariffId, tenantId);

    if (existing.isPresent()) {
      if (existing.get().rateBook().equals(command.rateBook())) {
        return;
      }

      throw TariffAlreadyExistsException.of(tariffId, tenantId);
    }

    Tariff tariff = Tariff.create(tariffId, tenantId, command.rateBook(), clock.now());

    tariffRepository.save(tariff);
  }
}
