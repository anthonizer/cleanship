package com.cleanship.rating.service.application.command;

import com.cleanship.rating.core.model.rate.RateBook;
import java.util.UUID;

public record UpdateTariffCommand(UUID tariffId, UUID tenantId, RateBook rateBook) {
  public static UpdateTariffCommand of(UUID tariffId, UUID tenantId, RateBook rateBook) {
    return new UpdateTariffCommand(tariffId, tenantId, rateBook);
  }
}
