package com.cleanship.rating.service.application.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.UUID;
import org.junit.jupiter.api.Test;

final class TariffNotFoundExceptionTest {
  private static final UUID TARIFF_ID = UUID.fromString("01a23de7-30cb-7008-bfff-aefc4e2b3a87");

  private static final UUID TENANT_ID = UUID.fromString("01a23de7-751b-7525-b26d-07c46ae64d24");

  @Test
  void should_have_valid_message() {
    TariffNotFoundException exception = TariffNotFoundException.of(TARIFF_ID, TENANT_ID);

    assertEquals(
        "Tariff \"01a23de7-30cb-7008-bfff-aefc4e2b3a87\" for tenant"
            + " \"01a23de7-751b-7525-b26d-07c46ae64d24\" not found",
        exception.getMessage());
  }

  @Test
  void should_throw_exception_when_tariff_id_is_null() {
    assertThrows(NullPointerException.class, () -> TariffNotFoundException.of(null, TENANT_ID));
  }

  @Test
  void should_throw_exception_when_tenant_id_is_null() {
    assertThrows(NullPointerException.class, () -> TariffNotFoundException.of(TARIFF_ID, null));
  }
}
