package com.cleanship.rating.service.application.command;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.UUID;
import org.junit.jupiter.api.Test;

final class CreateTariffCommandTest {
  private static UUID TARIFF_ID = UUID.fromString("01a23367-5cee-7567-950d-ae88fb0af34a");

  private static UUID TENANT_ID = UUID.fromString("01a2336b-40a9-772a-b5d2-314ad4044d22");

  @Test
  void should_store_tariff_id() {
    CreateTariffCommand command = CreateTariffCommand.of(TARIFF_ID, TENANT_ID);

    assertEquals(TARIFF_ID, command.tariffId());
  }

  @Test
  void should_store_tenant_id() {
    CreateTariffCommand command = CreateTariffCommand.of(TARIFF_ID, TENANT_ID);

    assertEquals(TENANT_ID, command.tenantId());
  }
}
