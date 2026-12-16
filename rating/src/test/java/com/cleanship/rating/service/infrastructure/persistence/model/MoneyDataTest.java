package com.cleanship.rating.service.infrastructure.persistence.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

final class MoneyDataTest {
  private static final int CENTS = 50_00;

  private static final String CURRENCY = "EUR";

  @Test
  void should_store_cents() {
    MoneyData money = MoneyData.of(CENTS, CURRENCY);

    assertEquals(CENTS, money.cents());
  }

  @Test
  void should_store_currency() {
    MoneyData money = MoneyData.of(CENTS, CURRENCY);

    assertEquals(CURRENCY, money.currency());
  }

  @Test
  void should_throw_exception_when_currency_is_null() {
    assertThrows(NullPointerException.class, () -> MoneyData.of(CENTS, null));
  }
}
