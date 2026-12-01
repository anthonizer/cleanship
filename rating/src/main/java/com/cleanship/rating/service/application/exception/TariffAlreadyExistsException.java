package com.cleanship.rating.service.application.exception;

import com.cleanship.rating.service.domain.model.TariffId;
import com.cleanship.rating.service.domain.model.TenantId;
import java.util.Objects;

public final class TariffAlreadyExistsException extends ApplicationException {
  private TariffAlreadyExistsException(TariffId tariffId, TenantId tenantId) {
    Objects.requireNonNull(tariffId);
    Objects.requireNonNull(tenantId);

    super(
        String.format(
            "Tariff \"%s\" for tenant \"%s\" already exists", tariffId.value(), tenantId.value()));
  }

  public static TariffAlreadyExistsException of(TariffId tariffId, TenantId tenantId) {
    return new TariffAlreadyExistsException(tariffId, tenantId);
  }
}
