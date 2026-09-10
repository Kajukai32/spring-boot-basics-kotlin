# Spring Boot Basics (Kotlin)

A learning project built following the [Philip Lackner Spring Boot with Kotlin course](https://www.youtube.com/playlist?list=PLQkwcJG4YTCRSQikwhtoApYs9ij_Hc5Z9) on YouTube.

A simple REST API that manages **quotes** using Spring Boot, Kotlin, JPA, and PostgreSQL (Supabase).

## Tech Stack

- **Kotlin** 2.2.21
- **Spring Boot** 4.0.8
- **Spring Web MVC** / REST
- **Spring Data JPA** (Hibernate)
- **Bean Validation** (Jakarta Validation)
- **PostgreSQL** (Supabase)
- **Gradle** with Kotlin DSL

## Project Structure

```
src/main/kotlin/com/arturojas32/spring_boot_basics_kotlin/
├── SpringBootBasicsKotlinApplication.kt   # Entry point
├── config/
│   └── QuotesConfig.kt                     # Custom configuration properties
├── controllers/
│   ├── HelloWorldController.kt             # Simple GET example
│   └── QuoteController.kt                  # CRUD endpoints for quotes
├── data/
│   ├── local/QuoteDto.kt                   # DTO (request/response body)
│   └── remote/QuoteEntity.kt               # JPA entity
├── exceptions/
│   └── QuoteNotFoundException.kt           # Custom exception
├── handlers/
│   └── QuotesExceptionHandler.kt           # @RestControllerAdvice error handling
├── repository/
│   └── QuoteRepository.kt                  # Spring Data JPA repository
├── service/
│   ├── QuotesService.kt                    # Business logic
│   └── QuoteMappers.kt                     # Entity <-> DTO mapping
├── RestConfig.kt                           # RestTemplate bean
└── Password.kt
```

## Prerequisites

- **JDK 21** (Java 21.x)
- **Gradle** (or use the included wrapper)
- A **PostgreSQL** database (e.g., Supabase free tier)

## Configuration

Set the database password via an environment variable before running:

```powershell
$env:POSTGRES_PASSWORD = "your-db-password"
```

The connection details live in `application.yml`. You can run different profiles (`dev`/`prod`):

```powershell
.\gradlew bootRun --args="--spring.profiles.active=prod"
```

## Running

```powershell
.\gradlew bootRun
```

The app starts on `http://localhost:8080`.

## API Endpoints

| Method | Endpoint       | Description                               |
|--------|----------------|-------------------------------------------|
| GET    | `/`            | Hello World                               |
| GET    | `/quotes`      | List quotes (optional `?q=` search)       |
| POST   | `/quotes`      | Create a new quote (validated body)       |
| PUT    | `/quotes`      | Update an existing quote                  |
| DELETE | `/quotes/{id}` | Delete a quote by id                      |

Example POST body:

```json
{
  "content": "Stay hungry, stay foolish.",
  "author": "Steve Jobs",
  "category": "wisdom"
}
```

## Notes

- Demonstrates constructor injection vs field injection (`@Autowired`).
- Custom validation constraints via `QuotesConfig` (min/max content length, required author, allowed categories).
- Exception handling with `@RestControllerAdvice`.
- Uses a `RestTemplate` bean for calling external REST APIs.