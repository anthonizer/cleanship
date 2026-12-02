package com.cleanship.rating.service.application.query;

import com.cleanship.rating.core.model.pricing.PriceBreakdown;
import com.cleanship.rating.service.domain.model.Tariff;
import com.cleanship.rating.service.domain.model.TariffId;
import com.cleanship.rating.service.domain.model.TenantId;
import com.cleanship.rating.service.domain.repository.TariffRepository;
import java.util.Objects;
import java.util.Optional;

public final class EvaluateTariffQueryHandler {
  private final TariffRepository tariffRepository;

  private EvaluateTariffQueryHandler(TariffRepository tariffRepository) {
    Objects.requireNonNull(tariffRepository);

    this.tariffRepository = tariffRepository;
  }

  public static EvaluateTariffQueryHandler of(TariffRepository tariffRepository) {
    return new EvaluateTariffQueryHandler(tariffRepository);
  }

  public Optional<PriceBreakdown> handle(EvaluateTariffQuery query) {
    Objects.requireNonNull(query);

    Tariff tariff =
        tariffRepository.get(TariffId.of(query.tariffId()), TenantId.of(query.tenantId()));

    return tariff.evaluate(query.shipment());
  }
}
