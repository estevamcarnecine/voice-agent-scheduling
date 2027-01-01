# Sebastian

Class booking and AI English practice for my private English students, built with Java and Spring Boot.

> Status: early development. This README describes only what works today. Planned features are listed under Roadmap.

## What works today

- A REST endpoint that books a free class slot for a student.
- Protection against double booking: the service locks the slot's row in PostgreSQL (`SELECT ... FOR UPDATE`) inside a transaction, so two students can't book the same slot at the same time.
- A browser interface for Sebastian: an animated orb that listens in English and shows what you said. Sebastian can't answer yet, because the AI chat endpoint is still on the roadmap.

## Roadmap

- [ ] Domain model with time slots and bookings, validation and proper error responses
- [ ] Automated tests (JUnit 5, Testcontainers) and CI with GitHub Actions
- [ ] Login with JWT and roles (teacher, student)
- [ ] Sebastian, an AI conversation partner on Gemini that can also book classes
- [ ] Voice practice in the browser (Web Speech API)
- [ ] Deployment on AWS

## Tech stack

Java 25 · Spring Boot 4.1 · Spring Data JPA · PostgreSQL 17 · Maven · Docker Compose

## How to run

You need JDK 25, Docker Desktop and Git.

```bash
git clone https://github.com/estevamcarnecine/voice-agent-scheduling.git
cd voice-agent-scheduling
docker compose up -d
cd backend
./mvnw spring-boot:run
```

In Windows Command Prompt or PowerShell, use `mvnw.cmd spring-boot:run` instead of the last line.

## Try it

1. Create a free slot (the app creates the table when it starts):

```bash
docker exec sebastian-db psql -U sebastian -d sebastian -c "INSERT INTO class_schedules (class_date_time, status) VALUES ('2026-12-10 18:00:00', 'AVAILABLE');"
```

2. Book it:

```bash
curl -i -X POST http://localhost:8080/api/schedule/book \
  -H "Content-Type: application/json" \
  -d '{"dateTime":"2026-12-10T18:00:00","studentName":"Ana"}'
```

The first call returns `200 OK` with the booking. Run it again and you get `409 Conflict`: the slot is taken. A time with no slot returns `404 Not Found`, and a missing name or date returns `400 Bad Request`.

## Open the interface

Open `frontend/index.html` in Chrome or Edge, click the orb (or press Space) and allow the microphone. It needs no build step, and it isn't connected to booking yet.

## Project structure

```
voice-agent-scheduling/
├── compose.yaml      PostgreSQL for local development
├── LEARNING.md       my daily learning log
├── frontend/         voice interface, one HTML file
└── backend/          Spring Boot API
    └── src/main/java/com/estevamcarnecine/sebastian/
        ├── SebastianApplication.java
        └── booking/  entity, repository, service and controller
```

## Author

Estevam Carnecine Silva · [LinkedIn](https://www.linkedin.com/in/estevam-carnecine-70a2b7383) · [GitHub](https://github.com/estevamcarnecine)