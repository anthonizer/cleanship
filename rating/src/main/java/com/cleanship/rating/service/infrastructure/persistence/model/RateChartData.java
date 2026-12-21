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

  public static RateChartData from(RateChart rateChart) {
    Objects.requireNonNull(rateChart);

    Set<RateData> rates = HashSet.newHashSet(rateChart.rates().size());
    for (Rate rate : rateChart.rates()) {
      rates.add(RateData.from(rate));
    }

    List<PriceModifierData> pricemodifiers = new ArrayList<>(rateChart.priceModifiers().size());
    for (PriceModifier priceModifier : rateChart.priceModifiers()) {
      pricemodifiers.add(PriceModifierData.from(priceModifier));
    }

    Set<ShipmentConstraintData> shipmentConstraints =
        HashSet.newHashSet(rateChart.shipmentConstraints().size());
    for (ShipmentConstraint shipmentConstraint : rateChart.shipmentConstraints()) {
      shipmentConstraints.add(ShipmentConstraintData.from(shipmentConstraint));
    }

    return new RateChartData(
        ZoneData.from(rateChart.zone()), rates, pricemodifiers, shipmentConstraints);
  }

  public RateChart toDomain() {
    Set<Rate> domainRates = HashSet.newHashSet(rates.size());
    for (RateData rate : rates) {
      domainRates.add(rate.toDomain());
    }

    List<PriceModifier> domainPriceModifiers = new ArrayList<>(pricemodifiers.size());
    for (PriceModifierData priceModifier : pricemodifiers) {
      domainPriceModifiers.add(priceModifier.toDomain());
    }

    Set<ShipmentConstraint> domainShipmentConstraints =
        HashSet.newHashSet(shipmentConstraints.size());
    for (ShipmentConstraintData shipmentConstraint : shipmentConstraints) {
      domainShipmentConstraints.add(shipmentConstraint.toDomain());
    }

    return RateChart.of(
        zone.toDomain(), domainRates, domainPriceModifiers, domainShipmentConstraints);
  }
}
