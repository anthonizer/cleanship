package com.cleanship.rating.service.application.query;

import com.cleanship.rating.service.application.repository.TariffQueryRepository;
import java.util.Objects;

public final class GetTariffQueryHandler {
  private final TariffQueryRepository tariffQueryRepository;

  private GetTariffQueryHandler(TariffQueryRepository tariffQueryRepository) {
    Objects.requireNonNull(tariffQueryRepository);

    this.tariffQueryRepository = tariffQueryRepository;
  }

  public static GetTariffQueryHandler of(TariffQueryRepository tariffQueryRepository) {
    return new GetTariffQueryHandler(tariffQueryRepository);
  }

  public TariffView handle(GetTariffQuery query) {
    Objects.requireNonNull(query);

    return tariffQueryRepository.get(query.tariffId(), query.tenantId());
  }
}
