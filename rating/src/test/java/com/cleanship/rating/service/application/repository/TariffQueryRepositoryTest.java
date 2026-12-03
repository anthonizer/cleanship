package com.cleanship.rating.service.application.repository;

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
import com.cleanship.rating.service.application.query.TariffView;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import org.junit.jupiter.api.Test;

final class TariffQueryRepositoryTest {
  @Test
  void should_get_successfully() {
    TariffView expected =
        TariffView.of(
            UUID.fromString("01a23df3-3410-7563-8786-4e4af77b8f72"),
            UUID.fromString("01a23df3-f59e-7645-b2a3-a85399f19171"),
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
                                Money.of(6_20, Currency.of("EUR"))))))),
            1);

    assertEquals(
        expected,
        tariffQueryRepository(Optional.of(expected)).get(expected.tariffId(), expected.tenantId()));
  }

  @Test
  void should_throw_exception_when_tariff_not_found() {
    UUID tariffId = UUID.fromString("01a23df7-c6cc-74d2-85b2-e053c751943e");

    UUID tenantId = UUID.fromString("01a23df8-0816-738f-8af8-b895efc0fcb1");

    assertThrows(
        TariffNotFoundException.class,
        () -> tariffQueryRepository(Optional.empty()).get(tariffId, tenantId));
  }

  private static TariffQueryRepository tariffQueryRepository(Optional<TariffView> tariffView) {
    return new TariffQueryRepository() {
      @Override
      public Optional<TariffView> find(UUID tariffId, UUID tenantId) {
        return tariffView;
      }
    };
  }
}
