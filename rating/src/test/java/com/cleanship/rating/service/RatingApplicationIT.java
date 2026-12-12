package com.cleanship.rating.service;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

@Import(TestcontainersConfiguration.class)
@SpringBootTest
class RatingApplicationIT {

  @Test
  void contextLoads() {}
}
