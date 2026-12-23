# THYNK API

Java 21 + Spring Boot + PostgreSQL backend.

## Run locally

1. Create a PostgreSQL database named `thynk`.
2. Set `DB_USERNAME` and `DB_PASSWORD` if your local credentials differ.
3. From this directory run:

```bash
mvn spring-boot:run
```

The API starts on port 8080. Check `GET http://localhost:8080/api/health`.

Flyway applies SQL migrations automatically. Hibernate validates the schema; it does not create or modify tables.

## Configuration

- `DATABASE_URL`: JDBC PostgreSQL URL (defaults to localhost).
- `DB_USERNAME`, `DB_PASSWORD`: database credentials.
- `CORS_ALLOWED_ORIGINS`: comma-separated frontend origins (defaults to Vite localhost).

Never commit production credentials. Keep the database URL and password in the backend host's environment variables.

## Initial schema

The first migration creates users, challenges, and attempts. Authentication and challenge/attempt endpoints will be added next; the health endpoint is the initial connectivity check.