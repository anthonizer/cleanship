package com.cleanship.rating.service.application.service;

import java.time.Instant;

public final class FakeClock implements Clock {
  private final Instant now;

  private FakeClock(Instant now) {
    this.now = now;
  }

  public static FakeClock of(Instant now) {
    return new FakeClock(now);
  }

  @Override
  public Instant now() {
    return now;
  }
}
