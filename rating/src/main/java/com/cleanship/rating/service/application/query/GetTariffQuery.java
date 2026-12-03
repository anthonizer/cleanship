package com.cleanship.rating.service.application.query;

import java.util.UUID;

public record GetTariffQuery(UUID tariffId, UUID tenantId) {
  public static GetTariffQuery of(UUID tariffId, UUID tenantId) {
    return new GetTariffQuery(tariffId, tenantId);
  }
}
