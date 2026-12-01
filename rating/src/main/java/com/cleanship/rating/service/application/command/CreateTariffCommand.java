package com.cleanship.rating.service.application.command;

import com.cleanship.rating.core.model.rate.RateBook;
import java.util.Objects;
import java.util.UUID;

public record CreateTariffCommand(UUID tariffId, UUID tenantId, RateBook rateBook) {
  public CreateTariffCommand {
    Objects.requireNonNull(tariffId);
    Objects.requireNonNull(tenantId);
    Objects.requireNonNull(rateBook);
  }

  public static CreateTariffCommand of(UUID tariffId, UUID tenantId, RateBook rateBook) {
    return new CreateTariffCommand(tariffId, tenantId, rateBook);
  }
}
