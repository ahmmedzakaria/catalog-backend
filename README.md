# Standalone Catalog backend foundation

Independent Java 21 / Spring Boot 3.5 Maven project. It does not connect to the existing NexaCore installation. This is a foundation, not a functional catalog backend: all application routes are denied, and authentication, persistence, publication, media and business APIs are not implemented.

Run `mvn test` and `mvn spring-boot:run`. The default port is 8181; override with `CATALOG_SERVER_PORT` after checking local port availability. Liveness and readiness are exposed at `/actuator/health/liveness` and `/actuator/health/readiness`. At this stage readiness only reflects the application process: it does not verify a database or storage.

Before adding persistence, review the proposed schema in the parent plan and obtain explicit permission for migration scripts. No database is configured or created by this foundation. Before exposing any business endpoints, implement and test session authentication, CSRF, permissions, and public visibility as specified in the plan. HTTPS is required for the configured secure session cookie.

The POM includes JPA, PostgreSQL, Flyway, OpenAPI and PostgreSQL integration-test dependencies for the planned implementation. Datasource auto-configuration is intentionally excluded until an isolated datasource and approved migrations are configured; remove that exclusion as part of enabling persistence. OpenAPI routes remain denied by the current fail-closed security policy.
