package com.cleanship.rating.service.application.repository;

import com.cleanship.rating.service.application.exception.TariffNotFoundException;
import com.cleanship.rating.service.application.query.TariffView;
import java.util.Optional;
import java.util.UUID;

public interface TariffQueryRepository {
  Optional<TariffView> find(UUID tariffId, UUID tenantId);

  default TariffView get(UUID tariffId, UUID tenantId) {
    return find(tariffId, tenantId)
        .orElseThrow(() -> TariffNotFoundException.of(tariffId, tenantId));
  }
}
