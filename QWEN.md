# Project Context: Eco-Tourism Microservices Platform

## Overview

This is a university project for the **Programiranje Sistema** (Systems Programming) course at RAF (Računarski Fakultet). It consists of two Spring Boot microservices that form part of an eco-tourism application:

1. **accomodation-service** (Port 8081) — Manages accommodation units (apartments, cabins, tents), their facilities, addresses, pricing tiers, availability calendars, and price calculation strategies.
2. **maintenance-service** (Port 8082) — Manages workers, maintenance tasks, work orders, and automatically generates maintenance logs.

The two services communicate via REST APIs. The accommodation service uses a Feign client (`MaintenanceClient`) to create work orders and retrieve maintenance logs from the maintenance service.

---

## Technologies

| Technology | Version / Detail |
|---|---|
| **Framework** | Spring Boot 3.4.3 (accomodation), Spring Boot 4.0.3 (maintenance) |
| **Language** | Java 17 |
| **Database** | PostgreSQL |
| **Build Tool** | Maven |
| **ORM** | Spring Data JPA / Hibernate |
| **API Docs** | Springdoc OpenAPI (Swagger UI) |
| **Inter-service comms** | Spring Cloud OpenFeign + Resilience4j (accomodation-service) |
| **Lombok** | Yes, for boilerplate reduction |
| **Design Patterns** | Strategy (pricing), Factory (accommodation unit types) |

---

## Project Structure

```
ps-project-2025-26-nmitrovic_bgocmanac_ppantic/
├── accomodation-service/          # Microservice 1 — Port 8081
│   ├── src/main/java/raf/ppantic/accomodation_service/
│   │   ├── AccomodationServiceApplication.java
│   │   ├── client/                # Feign client for maintenance-service
│   │   ├── config/                # Swagger config
│   │   ├── controller/            # REST controllers (Unit, Facility, Maintenance)
│   │   ├── dto/                   # Request/Response DTOs + maintenance DTOs
│   │   ├── entity/                # JPA entities + enums (UnitType, PricingStrategyType)
│   │   ├── exception/             # Global exception handler
│   │   ├── factory/               # Factory pattern for unit types (Apartment, Cabin, Tent)
│   │   ├── repository/            # Spring Data JPA repositories
│   │   ├── service/               # Business logic services
│   │   └── strategy/              # Strategy pattern for pricing (Seasonal, LastMinute, Promo)
│   └── src/main/resources/
│       ├── schema.sql             # DB schema
│       ├── data.sql               # Seed data
│       └── application.properties
│
└── maintenance-service/           # Microservice 2 — Port 8082
    ├── src/main/java/raf/ppantic/maintenance_service/
    │   ├── MaintenanceServiceApplication.java
    │   ├── config/                # Swagger config
    │   ├── controller/            # WorkerController, WorkOrderController
    │   ├── dto/                   # Request & Response DTOs
    │   ├── entity/                # JPA entities (Worker, WorkOrder, MaintenanceTask, MaintenanceLog)
    │   ├── repository/            # Spring Data JPA repositories
    │   └── service/               # WorkerService, WorkOrderService
    └── src/main/resources/
        ├── schema.sql             # DB schema
        ├── data.sql               # Seed data
        └── application.properties
```

---

## Databases

| Service | Database Name |
|---|---|
| Accomodation | `accommodation_db` |
| Maintenance | `maintenance_db` |

Both services use `spring.jpa.hibernate.ddl-auto=validate`, meaning the schema must exist before the application starts. Schemas and seed data are provided via `schema.sql` and `data.sql` in each service's `src/main/resources/`.

---

## Building and Running

### Prerequisites
- Java 17+
- PostgreSQL running locally
- Maven (or use the included `mvnw` wrapper)

### Setup Databases

```bash
psql -U your_username -d postgres
CREATE DATABASE accommodation_db;
CREATE DATABASE maintenance_db;
```

### Configure Credentials

Edit `src/main/resources/application.properties` in each service with your PostgreSQL credentials:

```properties
spring.datasource.username=your_username
spring.datasource.password=your_password
```

### Run Each Service

From the respective service directory:

```bash
./mvnw spring-boot:run
```

### Access Swagger UI

- **Accomodation Service:** http://localhost:8081/swagger-ui/index.html
- **Maintenance Service:** http://localhost:8082/swagger-ui/index.html

### Build (without running)

```bash
./mvnw clean package -DskipTests
```

### Run Tests

```bash
./mvnw test
```

---

## API Endpoints Summary

### Accomodation Service (8081)

| Method | Endpoint | Description |
|---|---|---|
| POST | `/units/addresses` | Add new address |
| POST | `/units` | Add new accommodation unit |
| GET | `/units` | List all units (filterable by city or type) |
| GET | `/units/{id}` | Get unit by ID |
| DELETE | `/units/{id}` | Delete unit by ID |
| POST | `/units/{id}/availability` | Block dates for a unit |
| GET | `/units/{id}/availability` | Check availability for dates |
| GET | `/units/{id}/price` | Calculate reservation price |
| POST | `/facilities` | Add new facility |
| GET | `/facilities` | List all facilities |
| POST | `/facilities/price-tiers` | Add pricing tier |
| GET | `/facilities/price-tiers/{unitId}` | Get pricing tiers for unit |
| POST | `/addresses` | Add new address |
| PUT | `/addresses/{id}` | Update address |
| DELETE | `/addresses/{id}` | Delete address |
| DELETE | `/price-tiers/{id}` | Delete pricing tier |

### Maintenance Service (8082)

| Method | Endpoint | Description |
|---|---|---|
| POST | `/workers` | Create worker |
| GET | `/workers` | List workers (filterable by specialization) |
| GET | `/workers/{id}` | Get worker by ID |
| DELETE | `/workers/{id}` | Delete worker |
| PUT | `/workers/{id}` | Update worker |
| POST | `/workers/tasks` | Create maintenance task |
| GET | `/workers/tasks` | List all tasks |
| GET | `/tasks/{id}` | Get task by ID |
| PUT | `/tasks/{id}` | Update task |
| DELETE | `/tasks/{id}` | Delete task |
| POST | `/work-orders` | Create work order |
| PATCH | `/work-orders/{id}/status` | Change work order status |
| GET | `/work-orders` | Filter work orders (by status, unitId, workerId) |
| GET | `/work-orders/units/{unitId}/logs` | Get maintenance history for unit |
| GET | `/work-orders/{id}` | Get/delete work order by ID |

---

## Architecture Notes

- **Layered Architecture:** Both services follow the standard Controller → Service → Repository → Entity pattern.
- **DTOs:** Separate request and response DTOs are used to decouple API contracts from domain models.
- **Design Patterns:**
  - **Strategy Pattern** in accommodation service for pricing (`PricingStrategy` interface with `SeasonalPricingStrategy`, `LastMinutePricingStrategy`, `PromoCodePricingStrategy`).
  - **Factory Pattern** in accommodation service for creating different unit types (`AccomodationUnitFactory` producing `ApartmentUnit`, `CabinUnit`, `TentUnit`).
- **Inter-Service Communication:** The accommodation service calls the maintenance service via a Feign client (`MaintenanceClient`) with Resilience4j for fault tolerance.
- **Global Exception Handling:** Centralized via `@RestControllerAdvice` in the accommodation service.

---

## Development Conventions

- **Package naming:** `raf.ppantic.<service-name>`
- **Lombok** is used extensively to reduce boilerplate (`@Data`, `@Builder`, `@AllArgsConstructor`, `@NoArgsConstructor`, etc.)
- **Validation:** `spring-boot-starter-validation` is included; DTOs use Jakarta validation annotations.
- **SQL Init:** Both services use `spring.sql.init.mode=always` with `continue-on-error=true` for development convenience.
