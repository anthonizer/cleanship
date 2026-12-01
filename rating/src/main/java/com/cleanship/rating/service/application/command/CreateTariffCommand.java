package com.cleanship.rating.service.application.command;

import java.util.UUID;

public record CreateTariffCommand(UUID tariffId, UUID tenantId) {
  public static CreateTariffCommand of(UUID tariffId, UUID tenantId) {
    return new CreateTariffCommand(tariffId, tenantId);
  }
}
