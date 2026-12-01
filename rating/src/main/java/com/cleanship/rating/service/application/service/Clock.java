package com.cleanship.rating.service.application.service;

import java.time.Instant;

public interface Clock {
  Instant now();
}
