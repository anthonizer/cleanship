package com.cleanship.rating.service.application.query;

import java.util.Objects;
import java.util.UUID;

public record GetTariffQuery(UUID tariffId, UUID tenantId) {
  public GetTariffQuery {
    Objects.requireNonNull(tariffId);
    Objects.requireNonNull(tenantId);
  }

  public static GetTariffQuery of(UUID tariffId, UUID tenantId) {
    return new GetTariffQuery(tariffId, tenantId);
  }
}
