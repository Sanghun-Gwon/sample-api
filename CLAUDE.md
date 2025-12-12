# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Build Commands

```bash
# Run application locally
./gradlew bootRun

# Build project
./gradlew build

# Run all tests
./gradlew test

# Run a single test class
./gradlew test --tests "com.example.sampleapi.SampleApiApplicationTests"

# Create executable JAR
./gradlew bootJar
```

## Docker Commands

```bash
# Build and run container
docker compose up -d

# View logs
docker compose logs -f

# Stop container
docker compose down
```

## Architecture

This is a Spring Boot 3.4.0 REST API with Java 21 using Gradle (Kotlin DSL).

**Package structure**: `com.example.sampleapi`
- `SampleApiApplication.java` - Main entry point
- `controller/` - REST controllers with `@RestController`

**Configuration**: `src/main/resources/application.yml`
- Server runs on port 8080
- Swagger UI: http://localhost:8080/swagger-ui.html
- OpenAPI docs: http://localhost:8080/api-docs

**Testing**: JUnit 5 with `@SpringBootTest` for integration tests
