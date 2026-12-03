package com.cleanship.rating.service.application.query;

import static org.junit.jupiter.api.Assertions.assertThrows;

import com.cleanship.rating.service.application.repository.InMemoryTariffQueryRepository;
import org.junit.jupiter.api.Test;

final class GetTariffQueryHandlerTest {
  private final InMemoryTariffQueryRepository tariffQueryRepository =
      InMemoryTariffQueryRepository.of();

  @Test
  void should_throw_exception_when_tariff_query_repository_is_null() {
    assertThrows(NullPointerException.class, () -> GetTariffQueryHandler.of(null));
  }
}
