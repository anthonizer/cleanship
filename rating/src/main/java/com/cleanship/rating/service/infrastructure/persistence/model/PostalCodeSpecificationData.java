package com.cleanship.rating.service.infrastructure.persistence.model;

import com.cleanship.rating.core.model.specification.AndPostalCodeSpecification;
import com.cleanship.rating.core.model.specification.AnyPostalCodeSpecification;
import com.cleanship.rating.core.model.specification.ContainsMatchingPostalCodeSpecification;
import com.cleanship.rating.core.model.specification.EndsWithMatchingPostalCodeSpecification;
import com.cleanship.rating.core.model.specification.EqualsMatchingPostalCodeSpecification;
import com.cleanship.rating.core.model.specification.NotPostalCodeSpecification;
import com.cleanship.rating.core.model.specification.OrPostalCodeSpecification;
import com.cleanship.rating.core.model.specification.PostalCodeSpecification;
import com.cleanship.rating.core.model.specification.StartsWithMatchingPostalCodeSpecification;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import java.util.Objects;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY, property = "type")
@JsonSubTypes({
  @JsonSubTypes.Type(value = PostalCodeSpecificationData.Any.class, name = "ANY"),
  @JsonSubTypes.Type(value = PostalCodeSpecificationData.StartsWith.class, name = "STARTS_WITH"),
  @JsonSubTypes.Type(value = PostalCodeSpecificationData.EndsWith.class, name = "ENDS_WITH"),
  @JsonSubTypes.Type(value = PostalCodeSpecificationData.Contains.class, name = "CONTAINS"),
  @JsonSubTypes.Type(value = PostalCodeSpecificationData.Equals.class, name = "EQUALS"),
  @JsonSubTypes.Type(value = PostalCodeSpecificationData.And.class, name = "AND"),
  @JsonSubTypes.Type(value = PostalCodeSpecificationData.Or.class, name = "OR"),
  @JsonSubTypes.Type(value = PostalCodeSpecificationData.Not.class, name = "NOT")
})
public sealed interface PostalCodeSpecificationData {
  public static PostalCodeSpecificationData from(PostalCodeSpecification postalCodeSpecification) {
    Objects.requireNonNull(postalCodeSpecification);

    return switch (postalCodeSpecification) {
      case AnyPostalCodeSpecification _ -> new Any();
      case StartsWithMatchingPostalCodeSpecification s -> new StartsWith(s.prefix());
      case EndsWithMatchingPostalCodeSpecification s -> new EndsWith(s.suffix());
      case ContainsMatchingPostalCodeSpecification s -> new Contains(s.sequence());
      case EqualsMatchingPostalCodeSpecification s -> new Equals(s.value());
      case AndPostalCodeSpecification s -> new And(from(s.left()), from(s.right()));
      case OrPostalCodeSpecification s -> new Or(from(s.left()), from(s.right()));
      case NotPostalCodeSpecification s -> new Not(from(s.postalCodeSpecification()));
    };
  }

  PostalCodeSpecification toDomain();

  record Any() implements PostalCodeSpecificationData {
    @Override
    public PostalCodeSpecification toDomain() {
      return PostalCodeSpecification.any();
    }
  }

  record StartsWith(String prefix) implements PostalCodeSpecificationData {
    public StartsWith {
      Objects.requireNonNull(prefix);
    }

    @Override
    public PostalCodeSpecification toDomain() {
      return PostalCodeSpecification.startsWith(prefix);
    }
  }

  record EndsWith(String suffix) implements PostalCodeSpecificationData {
    public EndsWith {
      Objects.requireNonNull(suffix);
    }

    @Override
    public PostalCodeSpecification toDomain() {
      return PostalCodeSpecification.endsWith(suffix);
    }
  }

  record Contains(String sequence) implements PostalCodeSpecificationData {
    public Contains {
      Objects.requireNonNull(sequence);
    }

    @Override
    public PostalCodeSpecification toDomain() {
      return PostalCodeSpecification.contains(sequence);
    }
  }

  record Equals(String value) implements PostalCodeSpecificationData {
    public Equals {
      Objects.requireNonNull(value);
    }

    @Override
    public PostalCodeSpecification toDomain() {
      return PostalCodeSpecification.isEqualTo(value);
    }
  }

  record And(PostalCodeSpecificationData left, PostalCodeSpecificationData right)
      implements PostalCodeSpecificationData {
    public And {
      Objects.requireNonNull(left);
      Objects.requireNonNull(right);
    }

    @Override
    public PostalCodeSpecification toDomain() {
      return left.toDomain().and(right.toDomain());
    }
  }

  record Or(PostalCodeSpecificationData left, PostalCodeSpecificationData right)
      implements PostalCodeSpecificationData {
    public Or {
      Objects.requireNonNull(left);
      Objects.requireNonNull(right);
    }

    @Override
    public PostalCodeSpecification toDomain() {
      return left.toDomain().or(right.toDomain());
    }
  }

  record Not(PostalCodeSpecificationData postalCodeSpecification)
      implements PostalCodeSpecificationData {
    public Not {
      Objects.requireNonNull(postalCodeSpecification);
    }

    @Override
    public PostalCodeSpecification toDomain() {
      return postalCodeSpecification.toDomain().not();
    }
  }
}
