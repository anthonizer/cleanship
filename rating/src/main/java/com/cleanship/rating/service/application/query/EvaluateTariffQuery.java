package com.cleanship.rating.service.application.query;

import com.cleanship.rating.core.model.shipment.Shipment;
import java.util.Objects;
import java.util.UUID;

public record EvaluateTariffQuery(UUID tariffId, UUID tenantId, Shipment shipment) {
  public EvaluateTariffQuery {
    Objects.requireNonNull(tariffId);
    Objects.requireNonNull(tenantId);
    Objects.requireNonNull(shipment);
  }

  public static EvaluateTariffQuery of(UUID tariffId, UUID tenantId, Shipment shipment) {
    return new EvaluateTariffQuery(tariffId, tenantId, shipment);
  }
}
