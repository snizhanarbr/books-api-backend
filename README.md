# Books API Backend

REST API for managing books and authors on Spring Boot. Supports CRUD, pagination, PostgreSQL. Designed for a full-stack library management system.

## Features
- CRUD for books/authors (POST/PUT/PATCH/GET/DELETE).
- Pagination.
- CORS for frontend (localhost:5173).
- Tests with H2.

## Tech stack
- Spring Boot, JPA, Maven.
- PostgreSQL + Docker.

## Quick Start
- Start infrastructure (runs in foreground, shows logs): `docker-compose up`
- Run the application: `./mvnw spring-boot:run`
- API available at http://localhost:8080

Endpoints:
- GET /books — list.
- PUT /books/{isbn} — add/update book.
- DELETE /books/{isbn} — delete.
