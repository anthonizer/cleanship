package com.cleanship.rating.service.application.repository;

import com.cleanship.rating.service.application.query.TariffView;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

public final class InMemoryTariffQueryRepository implements TariffQueryRepository {
  private final Map<Key, TariffView> tariffViews = new HashMap<>();

  private InMemoryTariffQueryRepository(Set<TariffView> tariffViews) {
    Objects.requireNonNull(tariffViews);

    for (TariffView tariffView : tariffViews) {
      this.tariffViews.put(new Key(tariffView.tariffId(), tariffView.tenantId()), tariffView);
    }
  }

  public static InMemoryTariffQueryRepository of(Set<TariffView> tariffViews) {
    return new InMemoryTariffQueryRepository(tariffViews);
  }

  public static InMemoryTariffQueryRepository of() {
    return new InMemoryTariffQueryRepository(Set.of());
  }

  @Override
  public Optional<TariffView> find(UUID tariffId, UUID tenantId) {
    Objects.requireNonNull(tariffId);
    Objects.requireNonNull(tenantId);

    return Optional.ofNullable(tariffViews.get(new Key(tariffId, tenantId)));
  }

  private record Key(UUID tariffId, UUID tenantId) {}
}
