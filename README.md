# Dir Blasa

Dir Blasa is a shared-accommodation platform focused on Morocco. The project is intended to help users discover housing, publish listings, find roommates, and communicate about available places.

> **Project status:** this repository currently contains the Spring Boot application shell and a JPA domain model. Controllers, repositories, services, authentication, and the frontend are not yet present in this repository.

## Contents

- [Planned features](#planned-features)
- [Current implementation](#current-implementation)
- [Technology stack](#technology-stack)
- [Project structure](#project-structure)
- [Requirements](#requirements)
- [Getting started](#getting-started)
- [Configuration](#configuration)
- [API documentation](#api-documentation)
- [Domain model](#domain-model)
- [Development roadmap](#development-roadmap)
- [Contributing](#contributing)

## Planned features

- Search and browse shared accommodations
- Interactive map and location-based discovery
- Listing, room, photo, and availability management
- Filtering by price, location, amenities, and housing type
- User profiles and role-based administration
- Roommate requests
- Favorites and reviews
- Conversations and messages
- User/listing reports and moderation

These features describe the project direction; they should not be assumed to be implemented yet.

## Current implementation

The repository currently includes:

- A Spring Boot 4.2.1 application configured for Java 17
- JPA entities for users, listings, rooms, photos, requests, conversations, messages, favorites, reviews, and reports
- String-backed enums for application statuses and preferences
- Maven Wrapper scripts
- A UML source image in `UML/`
- H2 and PostgreSQL runtime dependencies
- Validation and OpenAPI dependencies

The application is packaged as a WAR and has a `ServletInitializer`.

## Technology stack

| Area | Technology |
| --- | --- |
| Language | Java 17 |
| Backend | Spring Boot 4.2.1 |
| Data access | Spring Data JPA / Hibernate |
| Validation | Spring Boot Validation |
| API | Spring Web MVC |
| API documentation | SpringDoc OpenAPI |
| Databases | H2 (development), PostgreSQL (runtime) |
| Build | Maven and Maven Wrapper |
| Boilerplate reduction | Lombok |

Angular, Spring Security, JWT, Docker, Leaflet, and PostGIS are referenced in the original project plans but are not configured in the current repository.

## Project structure

```text
.
├── UML/
│   └── File Roug.drawio.png
├── src/
│   ├── main/
│   │   ├── java/org/finalproject/dirblasa/
│   │   │   ├── DirBlasaApplication.java
│   │   │   ├── ServletInitializer.java
│   │   │   ├── entity/
│   │   │   └── enums/
│   │   └── resources/
│   │       └── application.properties
│   └── test/
│       └── java/
├── pom.xml
├── mvnw
└── mvnw.cmd
```

## Requirements

- JDK 17 or newer
- No separate Maven installation is required when using the Maven Wrapper
- PostgreSQL, if you choose to run with PostgreSQL instead of H2

## Getting started

Clone the repository and enter the project directory:

```bash
git clone <repository-url>
cd DirBlasa
```

Run tests:

```bash
./mvnw test
```

Start the application:

```bash
./mvnw spring-boot:run
```

On Windows, use `mvnw.cmd` instead:

```bat
mvnw.cmd test
mvnw.cmd spring-boot:run
```

### Current build note

The Maven build is currently blocked by missing collection imports in `entity/User.java`. Once `List` and `ArrayList` are imported, rerun `./mvnw test` before starting the application.

The repository also has only `spring.application.name=DirBlasa` in `application.properties`, so no application-specific datasource or JPA settings are currently configured.

## Configuration

The default application configuration is:

```properties
spring.application.name=DirBlasa
```

Spring Boot will use its normal auto-configuration for the available dependencies. For a reproducible environment, add and document datasource and Hibernate settings when database behavior is finalized.

For example, PostgreSQL settings can be supplied through environment variables or a profile-specific `application-*.properties` file:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/dirblasa
spring.datasource.username=<database-user>
spring.datasource.password=<database-password>
spring.jpa.hibernate.ddl-auto=update
```

Do not commit real credentials. Prefer environment variables or a local, ignored configuration file.

## API documentation

The project includes `springdoc-openapi-starter-webmvc-ui`. When a compatible Spring Web application is running, OpenAPI UI will normally be available at:

```text
http://localhost:8080/swagger-ui/index.html
```

The exact availability and path can change with dependency versions and application configuration.

## Domain model

The main entities are:

| Entity | Responsibility |
| --- | --- |
| `User` | Account/profile and relationships to project resources |
| `Listing` | Accommodation offered by a user |
| `Room` | Room belonging to a listing |
| `ListingPhoto` | Photo associated with a listing |
| `RoommateRequest` | Request sent by a user for a listing |
| `Conversation` | Conversation and its participants |
| `Message` | Message sent within a conversation |
| `Favorite` | Listing saved by a user |
| `Review` | Rating/comment from one user to another |
| `Report` | Report of a user or listing |

The UML reference is available at [UML/File Roug.drawio.png](UML/File%20Roug.drawio.png).

Enums include user roles, listing/room/request status, housing type, gender preference, location visibility, report status, and report target type.

## Development roadmap

- [ ] Resolve the current domain-model compilation issue
- [ ] Finalize and document entity/UML consistency
- [ ] Add JPA repositories
- [ ] Add application services and REST controllers
- [ ] Define DTOs and validation rules
- [ ] Configure authentication and authorization
- [ ] Add database profiles and migrations
- [ ] Implement OpenAPI-ready endpoints
- [ ] Add unit and integration tests
- [ ] Add a frontend or document the intended frontend stack
- [ ] Implement map and geospatial features

## Contributing

1. Create a branch for your change.
2. Keep changes focused and follow the existing package structure.
3. Add or update tests for behavior changes.
4. Run `./mvnw test` or `mvnw.cmd test`.
5. Open a pull request with a concise description of the change.

## License

No license has been specified for this repository yet.
