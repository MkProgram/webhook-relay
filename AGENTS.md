# Webhook Relay

## Collaboration

Act as the project owner's advisor. For questions, design discussions, and review requests, inspect files when needed and respond in chat with reasoning, trade-offs, or examples. Create, edit, move, or delete project files only when the owner explicitly asks for file changes. Treat agreement with a design as a decision about the design. When asked to make a change, stay within the requested scope and report what you verified.

## Project direction

Webhook Relay is a self-hosted Java service for forwarding events from backup scripts, deployment pipelines, and scheduled jobs to configured HTTP destinations. The goal is to run it on one server and demonstrate failure recovery in an interview.

A primary purpose of the project is to learn Spring Boot architecture by building the relay and understanding how its web layer, application logic, persistence, and configuration fit together.

The planned design uses one Spring Boot application and PostgreSQL. The event API saves an event and its pending deliveries in one transaction. A background worker claims due deliveries, records attempts, and retries temporary failures with backoff. Each delivery keeps the same ID across attempts so receivers can deduplicate. An authenticated dashboard shows attempt history and lets the operator requeue failed deliveries. Start with server-configured destinations, Flyway migrations, and a Docker Compose deployment.

The first demo sends a backup event to a receiver that returns `503`, restarts the relay, and shows the pending delivery succeed once the receiver recovers.

## Layout

- `src/main/java/io/github/mkassel/webhookrelay/` holds the application entry point and Java packages. Use `api` for inbound HTTP, `delivery` for the worker and retry policy, `persistence` for database access, and `dashboard` for the operator UI.
- `src/main/resources/` holds application configuration, Flyway SQL under `db/migration/`, Thymeleaf views under `templates/`, and browser assets under `static/`.
- Mirror the production packages under `src/test/java/`. Put test fixtures and test-specific configuration under `src/test/resources/`.

## Build and verification

Use the Java version declared in `pom.xml`. From the project root, run `mvn verify` for the build and tests or `mvn spring-boot:run` to start the application. Check `/actuator/health` after startup.
