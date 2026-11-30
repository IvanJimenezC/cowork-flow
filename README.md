# CoWorkFlow API — Coworking Space & Booking Management System

![Java](https://img.shields.io/badge/Java-21-orange?style=flat-square&logo=openjdk)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.x-brightgreen?style=flat-square&logo=springboot)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-16-blue?style=flat-square&logo=postgresql)
![Docker](https://img.shields.io/badge/Docker-Compose-2496ED?style=flat-square&logo=docker)
![Flyway](https://img.shields.io/badge/Flyway-Migrations-CC0200?style=flat-square)

**CoWorkFlow** is a RESTful backend service designed to manage coworking workspaces, amenities, availability, and reservations. Built with **Java 21** and **Spring Boot**, this project emphasizes clean architecture, domain-driven packaging, concurrency control, and standardized error handling.

---

## Architecture & Engineering Decisions

This project follows **Package by Feature (Domain-Driven Packaging)** combined with strict layer separation inside each module (`controller`, `service`, `repository`, `domain`, `dto`):

```text
com.shipka.cowork_flow
├── shared/          # Cross-cutting concerns (JPA Auditing, RFC 7807 Exception Handling, Security)
├── user/            # User management, authentication, and role-based access (ADMIN, MEMBER)
├── space/           # Workspace catalog, dynamic filtering (JPA Specifications), and capacity rules
└── booking/         # Core reservation engine, overlap detection, and pricing calculations
```

### Key Technical Highlights
* **Concurrency & Data Integrity:** Uses JPA Optimistic Locking (`@Version`) on `Space` entities to prevent race conditions during simultaneous booking attempts, alongside database-level constraints (`CHECK` constraints and partial indexes) managed via **Flyway**.
* **Standardized Error Responses (RFC 7807):** Global exception handling via `@RestControllerAdvice` returning structured `ProblemDetail` payloads for validation errors, domain rule violations (`422`), and availability conflicts (`409`).
* **Immutable API Contracts:** Uses **Java Records** for request/response DTOs with Jakarta Bean Validation, completely decoupling the persistence layer from the REST API.
* **Dynamic Querying:** Implements the Specification pattern (`JpaSpecificationExecutor`) for type-safe, composable search filters without boilerplate queries.
* **UTC-First Time Management:** All timestamps are persisted and processed in UTC (`Instant` / `OffsetDateTime`) to prevent timezone drift.

---

## Tech Stack

* **Core:** Java 21, Spring Boot (Web, Data JPA, Validation, Security, Actuator)
* **Database & Migrations:** PostgreSQL 16, Flyway
* **Mapping & Boilerplate Reduction:** Lombok, Java Records
* **Testing:** JUnit 5, Mockito, Testcontainers (PostgreSQL)
* **Containerization:** Docker & Docker Compose

---

## Getting Started

### Prerequisites
* **Java 21** or higher
* **Docker** and **Docker Compose**
* **Maven** (or use the included `./mvnw` wrapper)

### 1. Clone the repository
```bash
git clone https://github.com/<your-username>/cowork-flow.git
cd cowork-flow
```

### 2. Start PostgreSQL with Docker Compose
```bash
docker compose up -d
```

### 3. Run the application
Flyway will automatically execute the database migrations (`db/migration/V1__init_schema.sql`) upon startup:
```bash
./mvnw spring-boot:run
```

The API will be available at `http://localhost:8080`.

---

## API Endpoints Overview (MVP)

### Workspaces (`/api/v1/spaces`)
| Method | Endpoint | Description | Access |
| :--- | :--- | :--- | :--- |
| `GET` | `/api/v1/spaces` | Search active spaces with pagination & filters (`type`, `minCapacity`, `maxRate`) | Public / Member |
| `GET` | `/api/v1/spaces/{id}` | Retrieve workspace details and amenities | Public / Member |
| `POST` | `/api/v1/spaces` | Register a new workspace | `ADMIN` |
| `PATCH` | `/api/v1/spaces/{id}/status` | Activate or deactivate a workspace | `ADMIN` |

### Bookings (`/api/v1/bookings`) *(In Progress)*
| Method | Endpoint | Description | Access |
| :--- | :--- | :--- | :--- |
| `POST` | `/api/v1/bookings` | Create a new reservation with overlap validation | `MEMBER` |
| `GET` | `/api/v1/bookings/my-bookings` | List authenticated user's booking history | `MEMBER` |
| `PATCH` | `/api/v1/bookings/{id}/cancel` | Cancel a booking applying time-window rules | `MEMBER` / `ADMIN` |

---

## Running Tests

To execute unit and integration tests:
```bash
./mvnw test
```

---

## Roadmap
- [x] **Sprint 0:** Infrastructure setup (Docker, PostgreSQL, Flyway migrations, RFC 7807 Global Exception Handler, JPA Auditing).
- [x] **Sprint 1:** Workspace module (`Space` domain, Specifications filtering, REST API, JUnit/Mockito unit tests).
- [x] **Sprint 2:** Booking engine (Time-range overlap validation, dynamic pricing, cancellation policies).
- [ ] **Sprint 3:** Security layer (Spring Security + JWT authentication & role authorization) & Integration Tests with Testcontainers.
