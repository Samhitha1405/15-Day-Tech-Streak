# Day 9: Task Manager REST API with Spring Data JPA

A Spring Boot REST API upgraded from in-memory storage (Day 8) to full relational database persistence using **Spring Data JPA**, **Hibernate**, **H2**, and **MySQL 8.0**.

## Tech Stack
- **Java:** 17
- **Framework:** Spring Boot 3.4.3 (Spring Web, Spring Data JPA, Spring Validation)
- **Databases:** H2 (file-based local testing) & MySQL 8.0
- **Build Tool:** Apache Maven

## Architecture
- `Task` — JPA `@Entity` mapped to the `tasks` table with Jakarta Bean Validation (`@NotBlank`).
- `TaskRepository` — Extends `JpaRepository<Task, Long>` for automatic CRUD and custom query derivation (`findByStatus`).
- `TaskService` — Encapsulates business logic and throws `TaskNotFoundException` for missing IDs.
- `TaskController` — Exposes RESTful endpoints under `/api/tasks` with `@Valid` request validation.
- `ApiExceptionHandler` — `@RestControllerAdvice` mapping validation failures (`400 Bad Request`) and missing resources (`404 Not Found`) to clean HTTP responses.

## API Endpoints

| Method | Endpoint | Description | Status Codes |
| :--- | :--- | :--- | :--- |
| `GET` | `/api/tasks` | Retrieve all tasks | `200 OK` |
| `GET` | `/api/tasks/{id}` | Retrieve a task by ID | `200 OK`, `404 Not Found` |
| `POST` | `/api/tasks` | Create a new task | `201 Created`, `400 Bad Request` |
| `PUT` | `/api/tasks/{id}` | Update an existing task | `200 OK`, `400 Bad Request`, `404 Not Found` |
| `DELETE` | `/api/tasks/{id}` | Delete a task by ID | `204 No Content`, `404 Not Found` |

## Configuration & Setup

### 1. Create the MySQL Database
```sql
CREATE DATABASE tasksdb;


spring.datasource.url=jdbc:mysql://localhost:3306/tasksdb
spring.datasource.username=root
spring.datasource.password=${DB_PASSWORD}
spring.jpa.hibernate.ddl-auto=update

./mvnw spring-boot:run
