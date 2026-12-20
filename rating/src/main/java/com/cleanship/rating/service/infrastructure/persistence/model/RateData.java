package com.cleanship.rating.service.infrastructure.persistence.model;

public interface RateData {
  public record FlatWeight(int minInclusive, int maxInclusive, MoneyData price) {}
}
