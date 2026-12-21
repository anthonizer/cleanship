package com.cleanship.rating.service.infrastructure.persistence.model;

import com.cleanship.rating.core.model.constraint.ShipmentConstraint;
import com.cleanship.rating.core.model.modifier.PriceModifier;
import com.cleanship.rating.core.model.rate.Rate;
import com.cleanship.rating.core.model.rate.RateChart;
import java.util.ArrayList;
import java.util.HashSet;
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

    rates = Set.copyOf(rates);

    pricemodifiers = List.copyOf(pricemodifiers);

    shipmentConstraints = Set.copyOf(shipmentConstraints);
  }

  public static RateChartData from(RateChart domain) {
    Set<RateData> rates = HashSet.newHashSet(domain.rates().size());
    for (Rate rate : domain.rates()) {
      rates.add(RateData.from(rate));
    }

    List<PriceModifierData> pricemodifiers = new ArrayList<>(domain.priceModifiers().size());
    for (PriceModifier priceModifier : domain.priceModifiers()) {
      pricemodifiers.add(PriceModifierData.from(priceModifier));
    }

    Set<ShipmentConstraintData> shipmentConstraints =
        HashSet.newHashSet(domain.shipmentConstraints().size());
    for (ShipmentConstraint shipmentConstraint : domain.shipmentConstraints()) {
      shipmentConstraints.add(ShipmentConstraintData.from(shipmentConstraint));
    }

    return new RateChartData(
        ZoneData.from(domain.zone()), rates, pricemodifiers, shipmentConstraints);
  }
}
