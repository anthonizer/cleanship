package com.cleanship.rating.service.infrastructure.persistence.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.cleanship.rating.core.model.specification.PostalCodeSpecification;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.json.JsonMapper;

final class PostalCodeSpecificationDataTest {
  private static final JsonMapper JSON_MAPPER = JsonMapper.builder().build();

  private static void assertJsonRoundTrip(PostalCodeSpecificationData data) {
    String json = JSON_MAPPER.writeValueAsString(data);

    PostalCodeSpecificationData deserialized =
        JSON_MAPPER.readValue(json, PostalCodeSpecificationData.class);

    assertEquals(data, deserialized);
  }

  @Test
  void should_throw_exception_when_from_null() {
    assertThrows(NullPointerException.class, () -> PostalCodeSpecificationData.from(null));
  }

  @Nested
  final class AnyTest {
    @Test
    void should_create_from_domain() {
      PostalCodeSpecification domain = PostalCodeSpecification.any();

      PostalCodeSpecificationData.Any expected = new PostalCodeSpecificationData.Any();

      assertEquals(expected, PostalCodeSpecificationData.from(domain));
    }

    @Test
    void should_transform_to_domain() {
      PostalCodeSpecificationData.Any data = new PostalCodeSpecificationData.Any();

      PostalCodeSpecification expected = PostalCodeSpecification.any();

      assertEquals(expected, data.toDomain());
    }

    @Test
    void should_round_trip_json() {
      assertJsonRoundTrip(new PostalCodeSpecificationData.Any());
    }
  }

  @Nested
  final class StartsWithTest {
    @Test
    void should_create_from_domain() {
      PostalCodeSpecification domain = PostalCodeSpecification.startsWith("75");

      PostalCodeSpecificationData.StartsWith expected =
          new PostalCodeSpecificationData.StartsWith("75");

      assertEquals(expected, PostalCodeSpecificationData.from(domain));
    }

    @Test
    void should_throw_exception_when_prefix_is_null() {
      assertThrows(
          NullPointerException.class, () -> new PostalCodeSpecificationData.StartsWith(null));
    }

    @Test
    void should_transform_to_domain() {
      PostalCodeSpecificationData.StartsWith data =
          new PostalCodeSpecificationData.StartsWith("75");

      PostalCodeSpecification expected = PostalCodeSpecification.startsWith("75");

      assertEquals(expected, data.toDomain());
    }

    @Test
    void should_round_trip_json() {
      assertJsonRoundTrip(new PostalCodeSpecificationData.StartsWith("75"));
    }
  }

  @Nested
  final class EndsWithTest {
    @Test
    void should_create_from_domain() {
      PostalCodeSpecification domain = PostalCodeSpecification.endsWith("000");

      PostalCodeSpecificationData.EndsWith expected =
          new PostalCodeSpecificationData.EndsWith("000");

      assertEquals(expected, PostalCodeSpecificationData.from(domain));
    }

    @Test
    void should_throw_exception_when_suffix_is_null() {
      assertThrows(
          NullPointerException.class, () -> new PostalCodeSpecificationData.EndsWith(null));
    }

    @Test
    void should_transform_to_domain() {
      PostalCodeSpecificationData.EndsWith data = new PostalCodeSpecificationData.EndsWith("000");

      PostalCodeSpecification expected = PostalCodeSpecification.endsWith("000");

      assertEquals(expected, data.toDomain());
    }

    @Test
    void should_round_trip_json() {
      assertJsonRoundTrip(new PostalCodeSpecificationData.EndsWith("000"));
    }
  }

  @Nested
  final class ContainsTest {
    @Test
    void should_create_from_domain() {
      PostalCodeSpecification domain = PostalCodeSpecification.contains("50");

      PostalCodeSpecificationData.Contains expected =
          new PostalCodeSpecificationData.Contains("50");

      assertEquals(expected, PostalCodeSpecificationData.from(domain));
    }

    @Test
    void should_throw_exception_when_sequence_is_null() {
      assertThrows(
          NullPointerException.class, () -> new PostalCodeSpecificationData.Contains(null));
    }

    @Test
    void should_transform_to_domain() {
      PostalCodeSpecificationData.Contains data = new PostalCodeSpecificationData.Contains("50");

      PostalCodeSpecification expected = PostalCodeSpecification.contains("50");

      assertEquals(expected, data.toDomain());
    }

    @Test
    void should_round_trip_json() {
      assertJsonRoundTrip(new PostalCodeSpecificationData.Contains("50"));
    }
  }

  @Nested
  final class EqualsTest {
    @Test
    void should_create_from_domain() {
      PostalCodeSpecification domain = PostalCodeSpecification.isEqualTo("75000");

      PostalCodeSpecificationData.Equals expected = new PostalCodeSpecificationData.Equals("75000");

      assertEquals(expected, PostalCodeSpecificationData.from(domain));
    }

    @Test
    void should_throw_exception_when_value_is_null() {
      assertThrows(NullPointerException.class, () -> new PostalCodeSpecificationData.Equals(null));
    }

    @Test
    void should_transform_to_domain() {
      PostalCodeSpecificationData data = new PostalCodeSpecificationData.Equals("75000");

      PostalCodeSpecification expected = PostalCodeSpecification.isEqualTo("75000");

      assertEquals(expected, data.toDomain());
    }

    @Test
    void should_round_trip_json() {
      assertJsonRoundTrip(new PostalCodeSpecificationData.Equals("75000"));
    }
  }

  @Nested
  final class AndTest {
    @Test
    void should_create_from_domain() {
      PostalCodeSpecification domain =
          PostalCodeSpecification.any().and(PostalCodeSpecification.any());

      PostalCodeSpecificationData.And expected =
          new PostalCodeSpecificationData.And(
              new PostalCodeSpecificationData.Any(), new PostalCodeSpecificationData.Any());

      assertEquals(expected, PostalCodeSpecificationData.from(domain));
    }

    @Test
    void should_throw_exception_when_left_is_null() {
      assertThrows(
          NullPointerException.class,
          () -> new PostalCodeSpecificationData.And(null, new PostalCodeSpecificationData.Any()));
    }

    @Test
    void should_throw_exception_when_right_is_null() {
      assertThrows(
          NullPointerException.class,
          () -> new PostalCodeSpecificationData.And(new PostalCodeSpecificationData.Any(), null));
    }

    @Test
    void should_transform_to_domain() {
      PostalCodeSpecificationData.And data =
          new PostalCodeSpecificationData.And(
              new PostalCodeSpecificationData.Any(), new PostalCodeSpecificationData.Any());

      PostalCodeSpecification expected =
          PostalCodeSpecification.any().and(PostalCodeSpecification.any());

      assertEquals(expected, data.toDomain());
    }

    @Test
    void should_round_trip_json() {
      assertJsonRoundTrip(
          new PostalCodeSpecificationData.And(
              new PostalCodeSpecificationData.Any(), new PostalCodeSpecificationData.Any()));
    }
  }

  @Nested
  final class OrTest {
    @Test
    void should_create_from_domain() {
      PostalCodeSpecification domain =
          PostalCodeSpecification.any().or(PostalCodeSpecification.any());

      PostalCodeSpecificationData.Or expected =
          new PostalCodeSpecificationData.Or(
              new PostalCodeSpecificationData.Any(), new PostalCodeSpecificationData.Any());

      assertEquals(expected, PostalCodeSpecificationData.from(domain));
    }

    @Test
    void should_throw_exception_when_left_is_null() {
      assertThrows(
          NullPointerException.class,
          () -> new PostalCodeSpecificationData.Or(null, new PostalCodeSpecificationData.Any()));
    }

    @Test
    void should_throw_exception_when_right_is_null() {
      assertThrows(
          NullPointerException.class,
          () -> new PostalCodeSpecificationData.Or(new PostalCodeSpecificationData.Any(), null));
    }

    @Test
    void should_transform_to_domain() {
      PostalCodeSpecificationData.Or data =
          new PostalCodeSpecificationData.Or(
              new PostalCodeSpecificationData.Any(), new PostalCodeSpecificationData.Any());

      PostalCodeSpecification expected =
          PostalCodeSpecification.any().or(PostalCodeSpecification.any());

      assertEquals(expected, data.toDomain());
    }

    @Test
    void should_round_trip_json() {
      assertJsonRoundTrip(
          new PostalCodeSpecificationData.Or(
              new PostalCodeSpecificationData.Any(), new PostalCodeSpecificationData.Any()));
    }
  }

  @Nested
  final class NotTest {
    @Test
    void should_create_from_domain() {
      PostalCodeSpecification domain = PostalCodeSpecification.any().not();

      PostalCodeSpecificationData.Not expected =
          new PostalCodeSpecificationData.Not(new PostalCodeSpecificationData.Any());

      assertEquals(expected, PostalCodeSpecificationData.from(domain));
    }

    @Test
    void should_throw_exception_when_postal_code_specification_is_null() {
      assertThrows(NullPointerException.class, () -> new PostalCodeSpecificationData.Not(null));
    }

    @Test
    void should_transform_to_domain() {
      PostalCodeSpecificationData data =
          new PostalCodeSpecificationData.Not(new PostalCodeSpecificationData.Any());

      PostalCodeSpecification expected = PostalCodeSpecification.any().not();

      assertEquals(expected, data.toDomain());
    }

    @Test
    void should_round_trip_json() {
      assertJsonRoundTrip(
          new PostalCodeSpecificationData.Not(new PostalCodeSpecificationData.Any()));
    }
  }
}
