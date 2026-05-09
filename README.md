# Betting API

A RESTful API for managing sports betting events and odds, built with Java and Spring Boot.

## Tech Stack

- Java 21
- Spring Boot 3.5
- Spring Data JPA + Hibernate
- MariaDB
- Docker & Docker Compose
- Maven
- Lombok

## API Documentation

Swagger UI is available at `http://localhost:8080/swagger-ui.html`

## Getting Started

### Prerequisites

- Docker
- Docker Compose

### Run with Docker

```bash
git clone https://github.com/PavoBarisic1/betting-api.git
cd betting-api
./mvnw clean package -DskipTests
docker compose up --build
```

Application will be available at `http://localhost:8080`

## API Endpoints

### Sports Events

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | /api/dogadaji | Get all events |
| GET | /api/dogadaji/{id} | Get event by ID |
| GET | /api/dogadaji?sport=FOOTBALL | Filter by sport |
| GET | /api/dogadaji?status=UPCOMING | Filter by status |
| GET | /api/dogadaji?sport=FOOTBALL&status=LIVE | Filter by sport and status |
| POST | /api/dogadaji | Create new event |
| PUT | /api/dogadaji/{id} | Update event |
| DELETE | /api/dogadaji/{id} | Delete event |

### Odds

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | /api/dogadaji/{id}/kvote | Get odds for event |
| POST | /api/dogadaji/{id}/kvote | Add odds to event |
| DELETE | /api/dogadaji/kvote/{id} | Delete odds |

## Example Requests

### Create Event

```json
POST /api/dogadaji
{
    "naziv": "Barcelona vs Real Madrid",
    "datum": "2026-06-15T20:30:00",
    "sport": "FOOTBALL"
}
```

### Add Odds

```json
POST /api/dogadaji/1/kvote
{
    "naziv": "Barcelona win",
    "vrijednost": 1.85
}
```

## Available Sports

`FOOTBALL` `BASKETBALL` `TENNIS` `BASEBALL` `HOCKEY`

## Event Status

| Status | Description |
|--------|-------------|
| UPCOMING | Event has not started yet |
| LIVE | Event is currently in progress |
| FINISHED | Event has ended |

## Project Structure

```
src/main/java/com/projekt1/betting_api/
├── controller/    # REST endpoints
├── service/       # Business logic
├── repository/    # Database communication
├── model/         # JPA entities and enums
└── exception/     # Custom exceptions and global handler
```

