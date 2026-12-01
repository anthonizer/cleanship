package com.cleanship.rating.service.application.command;

import com.cleanship.rating.service.application.service.Clock;
import com.cleanship.rating.service.domain.repository.TariffRepository;

public final class CreateTariffCommandHandler {
  private final TariffRepository tariffRepository;

  private final Clock clock;

  private CreateTariffCommandHandler(TariffRepository tariffRepository, Clock clock) {
    this.tariffRepository = tariffRepository;

    this.clock = clock;
  }

  public static CreateTariffCommandHandler of(TariffRepository tariffRepository, Clock clock) {
    return new CreateTariffCommandHandler(tariffRepository, clock);
  }
}
