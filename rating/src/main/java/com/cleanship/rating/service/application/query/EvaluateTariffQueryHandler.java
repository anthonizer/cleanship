package com.cleanship.rating.service.application.query;

import com.cleanship.rating.service.domain.repository.TariffRepository;
import java.util.Objects;

public final class EvaluateTariffQueryHandler {
  private final TariffRepository tariffRepository;

  private EvaluateTariffQueryHandler(TariffRepository tariffRepository) {
    Objects.requireNonNull(tariffRepository);

    this.tariffRepository = tariffRepository;
  }

  public static EvaluateTariffQueryHandler of(TariffRepository tariffRepository) {
    return new EvaluateTariffQueryHandler(tariffRepository);
  }
}
