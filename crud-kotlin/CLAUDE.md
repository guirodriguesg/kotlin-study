# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Build & Run Commands

```bash
./gradlew build          # Compile and package
./gradlew bootRun        # Start the application (localhost:8080)
./gradlew test           # Run all tests
./gradlew test --tests "com.kotlin.study.SomeTest"  # Run a single test class
./gradlew clean          # Remove build artifacts
```

On Windows use `gradlew.bat` instead of `./gradlew`.

## Stack

- **Spring Boot 4.1.0** with Spring MVC (REST) and Spring Data JPA
- **Kotlin 2.3.21** / Java 21
- **H2** embedded database (file-based: `./data/testdb`)
- **JUnit 5** for tests

## Architecture

Standard layered Spring Boot structure under `src/main/kotlin/com/kotlin/study/`:

```
controller/          REST endpoints
  request/           Inbound DTOs (@JvmRecord data classes)
  response/          Outbound DTOs (@JvmRecord data classes)
service/             Business logic (currently empty)
repository/          Spring Data JPA repositories (currently empty)
domain/entities/     JPA entities
```

The base API path for the `Pedido` resource is `/v1/pedido`.

## Key Architectural Notes

- `Pedido.java` is the only JPA entity and is written in **Java**, not Kotlin. Keep it in Java or be careful about Kotlin/JPA interop (open classes, no-arg constructors).
- `schema.sql` is always executed on startup (`spring.sql.init.mode=always`). It currently only defines a `messages` table — any new entity tables should be added there using `CREATE TABLE IF NOT EXISTS`.
- The `service/` and `repository/` packages are empty stubs — the controller currently calls no service layer.
- Compiler flags `-Xjsr305=strict` and `-Xannotation-default-target=param-property` are active; null-safety annotations are enforced.