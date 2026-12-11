# 0004. Persist tariffs with PostgreSQL JSONB, JDBC, and a transactional outbox

- **Status:** Accepted
- **Date:** 2026-12-10
- **Deciders:** @anthonizer

## Context

The `rating` service is ready for its persistence adapter (`infrastructure.persistence`). It must persist and query the `Tariff` aggregate (`TariffRepository`) and read projections (`TariffQueryRepository`) while respecting [ADR-0002](0002-rating-single-bounded-context-with-segregated-core.md) and [ADR-0003](0003-application-commands-use-rating-core-model.md):

- **`Tariff` is immutable** and reconstituted via `Tariff.reconstitute(...)`.
- **`RateBook` is a deep, polymorphic, recursive tree** (`RateChart` → `Zone` → `Subdivision` / `AND`/`OR`/`NOT` `PostalCodeSpecification`, sealed `Rate` and `PriceModifier` hierarchies). It is always loaded and saved as a whole.
- **Multi-tenancy and concurrency are core requirements:** every query and mutation is scoped by `(tariffId, tenantId)`, and concurrent updates must be detected via `Version` (optimistic locking).
- **Domain events (`TariffCreated`, `TariffUpdated`)** must be persisted atomically with aggregate state changes to avoid dual-write inconsistencies.
- **`rating-core` and `service.domain` must remain framework-free** (no JPA, Jackson, or JDBC annotations).

## Decision

1. **PostgreSQL with a hybrid relational + `JSONB` schema (managed via Flyway):**
   - `tariffs` table stores `id` (`UUID`), `tenant_id` (`UUID`), `version` (`INT`), and `rate_book` (`JSONB`), with primary key `(id, tenant_id)`.
   - Relational columns enforce tenant isolation and optimistic locking; `JSONB` stores the `RateBook` tree without a 10+ table join graph.
2. **Explicit SQL via Spring `JdbcClient` (JDBC) instead of JPA/Hibernate:**
   - Fits immutable domain objects (`Tariff.reconstitute(...)`) without dirty-checking proxies, no-arg constructors, or entity-mirror boilerplate.
   - Makes optimistic locking explicit: `UPDATE tariffs SET rate_book = ?::jsonb, version = ? WHERE id = ? AND tenant_id = ? AND version = ?`, throwing an optimistic-locking conflict exception when `0` rows are updated.
   - Allows `TariffQueryRepository` to project directly from `SELECT` into `TariffView` without instantiating the `Tariff` aggregate.
3. **Transactional Outbox via Spring Modulith Event Publication Registry (`spring-modulith-events-jdbc`):**
   - `PostgresTariffRepository.save(tariff)` publishes `tariff.uncommittedEvents()` (or infrastructure integration events mapped from them) through Spring's `ApplicationEventPublisher` inside the same database transaction as the `tariffs` insert/update.
   - Spring Modulith persists pending publications in its `event_publication` table atomically and handles retries and completion tracking.
4. **Infrastructure-owned JSON mapping:**
   - Serialization/deserialization between `RateBook` / `DomainEvent` and JSON (`JSONB` and `event_publication`) lives exclusively in `com.cleanship.rating.service.infrastructure.persistence` (using dedicated persistence/integration DTOs or Jackson mix-ins, never modifying `rating-core`).

## Alternatives considered

| Option | Pros | Cons |
|---|---|---|
| **Normalized relational tables for `RateBook`** | Queryable/updatable per chart or postal rule in SQL | Heavy schema (10+ tables, recursive postal specs), complex joins on every `find`/`get`, large mapping surface |
| **JPA / Hibernate** | Familiar Spring Boot default, built-in `@Version` | Requires mutable/proxy-friendly entities or full entity mirrors alongside `Tariff`, hides SQL control for `JSONB` + outbox |
| **Custom `outbox_events` table + polling scheduler** | Full control over schema and relay | Reimplements retry, locking, and completion tracking already provided by Spring Modulith |
| **Direct broker publish on `save`** | No outbox table | Dual-write risk: DB commit can succeed while broker publish fails (or vice versa) |

## Consequences

### Positive

- Simple schema (`tariffs` + Spring Modulith `event_publication`) and fast single-row reads/writes for `RateBook`.
- Zero ORM impedance mismatch with immutable `Tariff` and `rating-core` value objects.
- Atomic state + event persistence without maintaining custom outbox relay/retry plumbing.

### Negative

- Schema evolution of `RateBook` or `DomainEvent` stored in `JSONB` must remain backward-compatible (or be migrated via Flyway / versioned JSON payloads).
- Individual `RateChart` or `Zone` entries cannot be queried directly with standard SQL indexes without `JSONB` indexing.

### When to revisit

- Revisit `JSONB` if CleanShip needs fine-grained SQL queries or partial updates inside `RateBook` (e.g., querying across all tenants' postal rules in SQL).
- Revisit `JdbcClient` if relational complexity grows to the point where hand-written SQL becomes harder to maintain than an ORM.

## Enforcement

- **ArchUnit (`ArchitectureTest`)**: `rating-core` and `service.domain` remain free of `org.springframework..`, `jakarta..`, and `infrastructure..` dependencies.
- **Integration tests (Testcontainers PostgreSQL)**: verify Flyway migrations, tenant isolation, optimistic locking on `Version`, JSONB round-trip fidelity, and atomic outbox insertion.
