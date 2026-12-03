package com.cleanship.rating.service.application.query;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.UUID;
import org.junit.jupiter.api.Test;

final class GetTariffQueryTest {
  private static final UUID TARIFF_ID = UUID.fromString("01a23e35-0a92-70a9-bf98-7ff825c39828");

  private static final UUID TENANT_ID = UUID.fromString("01a23e35-559d-726f-9629-08a64f2a3406");

  @Test
  void should_store_tariff_id() {
    GetTariffQuery query = GetTariffQuery.of(TARIFF_ID, TENANT_ID);

    assertEquals(TARIFF_ID, query.tariffId());
  }

  @Test
  void should_store_tenant_id() {
    GetTariffQuery query = GetTariffQuery.of(TARIFF_ID, TENANT_ID);

    assertEquals(TENANT_ID, query.tenantId());
  }

  @Test
  void should_throw_exception_when_tariff_id() {
    assertThrows(NullPointerException.class, () -> GetTariffQuery.of(null, TENANT_ID));
  }

  @Test
  void should_throw_exception_when_tenant_id() {
    assertThrows(NullPointerException.class, () -> GetTariffQuery.of(TARIFF_ID, null));
  }
}
