package com.cleanship.rating.service.application.exception;

import java.util.Objects;
import java.util.UUID;

public final class TariffNotFoundException extends ApplicationException {
  private TariffNotFoundException(UUID tariffId, UUID tenantId) {
    Objects.requireNonNull(tariffId);
    Objects.requireNonNull(tenantId);

    super(
        String.format(
            "Tariff \"%s\" for tenant \"%s\" not found", tariffId.toString(), tenantId.toString()));
  }

  public static TariffNotFoundException of(UUID tariffId, UUID tenantId) {
    return new TariffNotFoundException(tariffId, tenantId);
  }
}
