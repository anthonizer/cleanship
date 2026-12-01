package com.cleanship.rating.service.domain.repository;

import com.cleanship.rating.service.domain.model.Tariff;
import com.cleanship.rating.service.domain.model.TariffId;
import com.cleanship.rating.service.domain.model.TenantId;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;

public final class InMemoryTariffRepository implements TariffRepository {
  private final Map<Key, Tariff> tariffs = new HashMap<>();

  private InMemoryTariffRepository(Set<Tariff> tariffs) {
    Objects.requireNonNull(tariffs);

    for (Tariff tariff : tariffs) {
      save(tariff);
    }
  }

  public static InMemoryTariffRepository of() {
    return new InMemoryTariffRepository(Set.of());
  }

  public static InMemoryTariffRepository of(Set<Tariff> tariffs) {
    return new InMemoryTariffRepository(tariffs);
  }

  @Override
  public void save(Tariff tariff) {
    Objects.requireNonNull(tariff);

    tariffs.put(new Key(tariff.id(), tariff.tenantId()), tariff);
  }

  @Override
  public Optional<Tariff> find(TariffId tariffId, TenantId tenantId) {
    Objects.requireNonNull(tariffId);
    Objects.requireNonNull(tenantId);

    return Optional.ofNullable(tariffs.get(new Key(tariffId, tenantId)));
  }

  private record Key(TariffId tariffId, TenantId tenantId) {}
}
