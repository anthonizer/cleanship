package com.cleanship.rating.service.application.command;

import com.cleanship.rating.service.application.service.Clock;
import com.cleanship.rating.service.domain.repository.TariffRepository;
import java.util.Objects;

public final class UpdateTariffCommandHandler {
  private TariffRepository tariffRepository;

  private Clock clock;

  private UpdateTariffCommandHandler(TariffRepository tariffRepository, Clock clock) {
    Objects.requireNonNull(tariffRepository);
    Objects.requireNonNull(clock);

    this.tariffRepository = tariffRepository;

    this.clock = clock;
  }

  public static UpdateTariffCommandHandler of(TariffRepository tariffRepository, Clock clock) {
    return new UpdateTariffCommandHandler(tariffRepository, clock);
  }
}
