package com.cleanship.rating.service.infrastructure.persistence.model;

import java.util.List;
import java.util.Objects;
import java.util.Set;

public record RateChartData(
    ZoneData zone,
    Set<RateData> rates,
    List<PriceModifierData> pricemodifiers,
    Set<ShipmentConstraintData> shipmentConstraints) {
  public RateChartData {
    Objects.requireNonNull(zone);
    Objects.requireNonNull(rates);
    Objects.requireNonNull(pricemodifiers);
    Objects.requireNonNull(shipmentConstraints);
  }
}
