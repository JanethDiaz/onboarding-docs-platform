# Coding Standards

- Java 17, Spring Boot 3.x
- Prefer constructor injection
- Controllers thin, service layer holds business rules
- DTOs validated with Bean Validation
- Do not expose entities directly in REST
- Logging: INFO for business events, ERROR for failures; never log secrets
- Tests: focus on service layer with Mockito
