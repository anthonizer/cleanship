package com.cleanship.rating.service.application.command;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.UUID;
import org.junit.jupiter.api.Test;

final class CreateTariffCommandTest {
  private static UUID TARIFF_ID = UUID.fromString("01a23367-5cee-7567-950d-ae88fb0af34a");

  @Test
  void should_store_tariff_id() {
    CreateTariffCommand command = CreateTariffCommand.of(TARIFF_ID);

    assertEquals(TARIFF_ID, command.tariffId());
  }
}
