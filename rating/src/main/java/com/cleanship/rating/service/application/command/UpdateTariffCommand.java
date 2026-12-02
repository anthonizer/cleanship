package com.cleanship.rating.service.application.command;

import com.cleanship.rating.core.model.rate.RateBook;
import java.util.Objects;
import java.util.UUID;

public record UpdateTariffCommand(UUID tariffId, UUID tenantId, RateBook rateBook) {
  public UpdateTariffCommand {
    Objects.requireNonNull(tariffId);
  }

  public static UpdateTariffCommand of(UUID tariffId, UUID tenantId, RateBook rateBook) {
    return new UpdateTariffCommand(tariffId, tenantId, rateBook);
  }
}
