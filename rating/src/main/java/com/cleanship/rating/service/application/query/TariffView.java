package com.cleanship.rating.service.application.query;

import com.cleanship.rating.core.model.rate.RateBook;
import java.util.Objects;
import java.util.UUID;

public record TariffView(UUID tariffId, UUID tenantId, RateBook rateBook, int version) {
  public TariffView {
    Objects.requireNonNull(tariffId);
    Objects.requireNonNull(tenantId);
    Objects.requireNonNull(rateBook);
  }

  public static TariffView of(UUID tariffId, UUID tenantId, RateBook rateBook, int version) {
    return new TariffView(tariffId, tenantId, rateBook, version);
  }

  public TariffView withRateBook(RateBook rateBook) {
    Objects.requireNonNull(rateBook);

    return new TariffView(tariffId, tenantId, rateBook, version);
  }

  public TariffView withVersion(int version) {
    return new TariffView(tariffId, tenantId, rateBook, version);
  }
}
