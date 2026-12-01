package com.cleanship.rating.service.application.command;

import com.cleanship.rating.service.application.service.Clock;
import com.cleanship.rating.service.domain.model.Tariff;
import com.cleanship.rating.service.domain.model.TariffId;
import com.cleanship.rating.service.domain.model.TenantId;
import com.cleanship.rating.service.domain.repository.TariffRepository;
import java.util.Objects;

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

    Tariff tariff =
        Tariff.create(
            TariffId.of(command.tariffId()),
            TenantId.of(command.tenantId()),
            command.rateBook(),
            clock.now());

    tariffRepository.save(tariff);
  }
}
