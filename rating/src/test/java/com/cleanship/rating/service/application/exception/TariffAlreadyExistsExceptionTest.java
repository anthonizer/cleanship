package com.cleanship.rating.service.application.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.cleanship.rating.service.domain.model.TariffId;
import com.cleanship.rating.service.domain.model.TenantId;
import java.util.UUID;
import org.junit.jupiter.api.Test;

final class TariffAlreadyExistsExceptionTest {
  private static final TariffId TARIFF_ID =
      TariffId.of(UUID.fromString("01a233d3-eae8-72ad-8adf-e6f583b552ea"));

  private static final TenantId TENANT_ID =
      TenantId.of(UUID.fromString("01a233d4-40d7-701c-a2fa-1072f3790497"));

  @Test
  void should_have_valid_message() {
    TariffAlreadyExistsException exception = TariffAlreadyExistsException.of(TARIFF_ID, TENANT_ID);

    assertEquals(
        "Tariff \"01a233d3-eae8-72ad-8adf-e6f583b552ea\" for tenant"
            + " \"01a233d4-40d7-701c-a2fa-1072f3790497\" already exists",
        exception.getMessage());
  }

  @Test
  void should_throw_exception_when_tariff_id_is_null() {
    assertThrows(
        NullPointerException.class, () -> TariffAlreadyExistsException.of(null, TENANT_ID));
  }

  @Test
  void should_throw_exception_when_tenant_id_is_null() {
    assertThrows(
        NullPointerException.class, () -> TariffAlreadyExistsException.of(TARIFF_ID, null));
  }
}
