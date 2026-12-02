package com.cleanship.rating.service.application.command;

import com.cleanship.rating.service.application.service.Clock;
import com.cleanship.rating.service.domain.model.Tariff;
import com.cleanship.rating.service.domain.model.TariffId;
import com.cleanship.rating.service.domain.model.TenantId;
import com.cleanship.rating.service.domain.repository.TariffRepository;
import java.util.Objects;

public final class UpdateTariffCommandHandler {
  private final TariffRepository tariffRepository;

  private final Clock clock;

  private UpdateTariffCommandHandler(TariffRepository tariffRepository, Clock clock) {
    Objects.requireNonNull(tariffRepository);
    Objects.requireNonNull(clock);

    this.tariffRepository = tariffRepository;

    this.clock = clock;
  }

  public static UpdateTariffCommandHandler of(TariffRepository tariffRepository, Clock clock) {
    return new UpdateTariffCommandHandler(tariffRepository, clock);
  }

  public void handle(UpdateTariffCommand command) {
    Objects.requireNonNull(command);

    Tariff tariff =
        tariffRepository.get(TariffId.of(command.tariffId()), TenantId.of(command.tenantId()));

    Tariff updatedTariff = tariff.update(command.rateBook(), clock.now());

    if (updatedTariff == tariff) {
      return;
    }
    tariffRepository.save(updatedTariff);
  }
}
