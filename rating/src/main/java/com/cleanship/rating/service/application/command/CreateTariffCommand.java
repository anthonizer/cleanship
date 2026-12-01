package com.cleanship.rating.service.application.command;

import java.util.UUID;

public record CreateTariffCommand(UUID tariffId) {
  public static CreateTariffCommand of(UUID tariffId) {
    return new CreateTariffCommand(tariffId);
  }
}
