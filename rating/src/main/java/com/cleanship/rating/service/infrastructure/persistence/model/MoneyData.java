package com.cleanship.rating.service.infrastructure.persistence.model;

import java.util.Objects;

public record MoneyData(long cents, String currency) {
  public MoneyData {
    Objects.requireNonNull(currency);
  }

  public static MoneyData of(long cents, String currency) {
    return new MoneyData(cents, currency);
  }
}
