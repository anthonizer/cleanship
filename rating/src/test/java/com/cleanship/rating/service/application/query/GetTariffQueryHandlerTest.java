package com.cleanship.rating.service.application.query;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.cleanship.rating.core.model.location.Country;
import com.cleanship.rating.core.model.money.Currency;
import com.cleanship.rating.core.model.money.Money;
import com.cleanship.rating.core.model.rate.Rate;
import com.cleanship.rating.core.model.rate.RateBook;
import com.cleanship.rating.core.model.rate.RateChart;
import com.cleanship.rating.core.model.shipment.Weight;
import com.cleanship.rating.core.model.zone.Subdivision;
import com.cleanship.rating.core.model.zone.SubdivisionName;
import com.cleanship.rating.core.model.zone.Zone;
import com.cleanship.rating.core.model.zone.ZoneName;
import com.cleanship.rating.service.application.exception.TariffNotFoundException;
import com.cleanship.rating.service.application.repository.InMemoryTariffQueryRepository;
import java.util.Set;
import java.util.UUID;
import org.junit.jupiter.api.Test;

final class GetTariffQueryHandlerTest {
  private final InMemoryTariffQueryRepository tariffQueryRepository =
      InMemoryTariffQueryRepository.of();

  @Test
  void should_throw_exception_when_tariff_query_repository_is_null() {
    assertThrows(NullPointerException.class, () -> GetTariffQueryHandler.of(null));
  }

  @Test
  void should_handle_successfully() {
    GetTariffQuery query =
        GetTariffQuery.of(
            UUID.fromString("01a23e3e-1189-748a-b702-86aaf45ac511"),
            UUID.fromString("01a23e3e-3fc1-7241-8cff-e62eb8ddcd7e"));

    TariffView expected =
        TariffView.of(
            UUID.fromString("01a23e3e-1189-748a-b702-86aaf45ac511"),
            UUID.fromString("01a23e3e-3fc1-7241-8cff-e62eb8ddcd7e"),
            RateBook.of(
                Set.of(
                    RateChart.of(
                        Zone.of(
                            ZoneName.of("France"),
                            Set.of(Subdivision.of(SubdivisionName.of("France"), Country.of("FR")))),
                        Set.of(
                            Rate.flatWeight(
                                Weight.of(1),
                                Weight.of(499),
                                Money.of(6_50, Currency.of("EUR"))))))),
            1);

    InMemoryTariffQueryRepository tariffQueryRepository =
        InMemoryTariffQueryRepository.of(Set.of(expected));

    GetTariffQueryHandler handler = GetTariffQueryHandler.of(tariffQueryRepository);

    assertEquals(expected, handler.handle(query));
  }

  @Test
  void should_throw_exception_when_handle_null_query() {
    GetTariffQueryHandler handler = GetTariffQueryHandler.of(tariffQueryRepository);

    assertThrows(NullPointerException.class, () -> handler.handle(null));
  }

  @Test
  void should_throw_exception_when_tariff_not_found() {
    GetTariffQueryHandler handler = GetTariffQueryHandler.of(tariffQueryRepository);

    GetTariffQuery query =
        GetTariffQuery.of(
            UUID.fromString("01a23e45-7268-74ca-ad32-ba1279c8ac84"),
            UUID.fromString("01a23e45-9c4a-775d-9a0e-419228cc48a0"));

    assertThrows(TariffNotFoundException.class, () -> handler.handle(query));
  }
}
