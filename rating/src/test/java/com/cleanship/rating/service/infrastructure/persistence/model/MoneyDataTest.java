package com.cleanship.rating.service.infrastructure.persistence.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.cleanship.rating.core.model.money.Currency;
import com.cleanship.rating.core.model.money.Money;
import org.junit.jupiter.api.Test;

final class MoneyDataTest {
  private static final long CENTS = 50_00;

  private static final String CURRENCY = "EUR";

  @Test
  void should_store_cents() {
    MoneyData money = new MoneyData(CENTS, CURRENCY);

    assertEquals(CENTS, money.cents());
  }

  @Test
  void should_store_currency() {
    MoneyData money = new MoneyData(CENTS, CURRENCY);

    assertEquals(CURRENCY, money.currency());
  }

  @Test
  void should_throw_exception_when_currency_is_null() {
    assertThrows(NullPointerException.class, () -> new MoneyData(CENTS, null));
  }

  @Test
  void should_create_from_domain() {
    Money domain = Money.of(22_00, Currency.of("EUR"));

    MoneyData expected = new MoneyData(22_00, "EUR");

    assertEquals(expected, MoneyData.from(domain));
  }

  @Test
  void should_throw_exception_when_create_from_null() {
    assertThrows(NullPointerException.class, () -> MoneyData.from(null));
  }

  @Test
  void should_transform_to_domain() {
    Money expected = Money.of(29_90, Currency.of("EUR"));

    MoneyData moneyData = MoneyData.from(expected);

    assertEquals(expected, moneyData.toDomain());
  }
}
