package com.cleanship.rating.service.application.query;

import static org.junit.jupiter.api.Assertions.assertThrows;

import com.cleanship.rating.service.domain.repository.InMemoryTariffRepository;
import org.junit.jupiter.api.Test;

final class EvaluateTariffQueryHandlerTest {
  private InMemoryTariffRepository tariffRepository;

  @Test
  void should_throw_exception_when_tariff_repository_is_null() {
    assertThrows(NullPointerException.class, () -> EvaluateTariffQueryHandler.of(null));
  }
}
