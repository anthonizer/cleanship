package com.cleanship.rating.service.domain.repository;

import com.cleanship.rating.service.domain.model.TariffId;
import com.cleanship.rating.service.domain.model.TenantId;

public record Key(TariffId tariffId, TenantId tenantId) {}
