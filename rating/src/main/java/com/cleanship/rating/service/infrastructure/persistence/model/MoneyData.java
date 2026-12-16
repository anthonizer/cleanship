package com.cleanship.rating.service.infrastructure.persistence.model;

public record MoneyData(int cents, String currency) {
  public static MoneyData of(int cents, String currency) {
    return new MoneyData(cents, currency);
  }
}
