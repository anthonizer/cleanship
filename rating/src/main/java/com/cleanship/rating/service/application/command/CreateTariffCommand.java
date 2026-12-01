package com.cleanship.rating.service.application.command;

import com.cleanship.rating.core.model.rate.RateBook;
import java.util.UUID;

public record CreateTariffCommand(UUID tariffId, UUID tenantId, RateBook rateBook) {
  public static CreateTariffCommand of(UUID tariffId, UUID tenantId, RateBook rateBook) {
    return new CreateTariffCommand(tariffId, tenantId, rateBook);
  }
}
