# Vyom Gami

**Vyom Gami** (व्योम गामी) — a space explorer.

A Kotlin + Spring Boot backend engineering playground for learning and experimenting with modern backend systems.

## Technology

- Kotlin, Java 21, Gradle Groovy DSL
- Spring Boot 4.2.1
- Spring MVC, GraphQL and WebSocket transport
- Spring Data JPA, Spring JDBC, PostgreSQL and Flyway
- Spring Batch
- Spring Security: OAuth2 Resource Server/Client, LDAP and SAML 2.0 Service Provider
- Spring Cloud OpenFeign
- Actuator, Micrometer Tracing and OpenTelemetry OTLP
- JUnit Jupiter 5/6 via Spring Boot's managed test stack, Mockito and Testcontainers
- Grafana k6 for HTTP/WebSocket load testing

## Prerequisites

- JDK 21
- Gradle (or generate the Gradle wrapper with `gradle wrapper`)
- PostgreSQL 16+
- Grafana k6 (for load tests)

## Run locally

Create a local PostgreSQL database and user, then set environment variables if you do not want to use the local defaults:

```bash
export DB_URL=jdbc:postgresql://localhost:5432/vyom_gami
export DB_USERNAME=vyom
export DB_PASSWORD=change-me
gradle bootRun
```

Run tests:

```bash
gradle test
```

Run the k6 smoke test:

```bash
k6 run load-tests/http-smoke.js
```

## Design notes

- Scheduling and asynchronous execution are enabled at the application level; use `@Scheduled` and `@Async` only where they make architectural sense.
- GraphQL WebSocket transport is for GraphQL subscriptions. It is not a generic WebSocket message broker.
- LDAP support here is for LDAP-backed authentication/integration. An LDAP directory server is a separate service; LDAP itself is not an OAuth2 authorization server.
- SAML support is configured as a SAML 2.0 Service Provider, not an Identity Provider.
- Logback remains the default logging backend supplied by Spring Boot.
- JUnit Jupiter and Mockito are used for tests; Kotlin's `kotlin.test` is intentionally not included.
- k6 scripts are JavaScript, separate from the Kotlin application.

## Scope

This repository is a learning sandbox. Never commit secrets, access tokens, private keys, production data, or employer-owned source/configuration.
