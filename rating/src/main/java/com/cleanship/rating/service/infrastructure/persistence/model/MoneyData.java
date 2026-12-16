package com.cleanship.rating.service.infrastructure.persistence.model;

import java.util.Objects;

public record MoneyData(int cents, String currency) {
  public MoneyData {
    Objects.requireNonNull(currency);
  }

  public static MoneyData of(int cents, String currency) {
    return new MoneyData(cents, currency);
  }
}
