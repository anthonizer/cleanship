package com.cleanship.rating.service.infrastructure.persistence.model;

import com.cleanship.rating.core.model.money.Currency;
import com.cleanship.rating.core.model.money.Money;
import java.util.Objects;

public record MoneyData(long cents, String currency) {
  public MoneyData {
    Objects.requireNonNull(currency);
  }

  public static MoneyData of(long cents, String currency) {
    return new MoneyData(cents, currency);
  }

  public static MoneyData from(Money money) {
    Objects.requireNonNull(money);

    return new MoneyData(money.cents(), money.currency().code());
  }

  public Money toDomain() {
    return Money.of(cents, Currency.of(currency));
  }
}
