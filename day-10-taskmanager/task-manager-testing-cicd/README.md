# Task Manager API — Testing & CI/CD Practical

A small Spring Boot REST API demonstrating JUnit 5, Mockito, MockMvc, an H2 database, and a GitHub Actions CI pipeline.

![Java CI](https://github.com/USERNAME/REPO/actions/workflows/ci.yml/badge.svg)

> Replace `USERNAME` and `REPO` in the badge URL after creating your GitHub repository.

## Tech stack

- Java 17
- Spring Boot 3.3.5
- Spring Web and Spring Data JPA
- H2 in-memory database
- JUnit 5, Mockito, MockMvc
- Maven and GitHub Actions

## Project structure

```text
task-manager/
├── .github/workflows/ci.yml
├── src/
│   ├── main/java/com/example/taskmanager/
│   │   ├── TaskManagerApplication.java
│   │   ├── Task.java
│   │   ├── TaskRepository.java
│   │   ├── TaskService.java
│   │   ├── TaskController.java
│   │   └── TaskNotFoundException.java
│   ├── main/resources/application.properties
│   └── test/java/com/example/taskmanager/
│       ├── TaskServiceTest.java
│       ├── TaskControllerTest.java
│       └── TaskRepositoryTest.java
└── pom.xml
```

## Run locally

Requirements: JDK 17 and Maven 3.6.3 or newer.

```bash
mvn clean test
mvn spring-boot:run
```

The API starts at `http://localhost:8080`. H2 is in-memory, so data resets when the application restarts.

## API endpoints

| Method | Endpoint | Purpose | Success status |
|---|---|---|---|
| GET | `/api/tasks` | List all tasks | 200 |
| GET | `/api/tasks/{id}` | Get one task | 200 |
| POST | `/api/tasks` | Create a task | 201 |
| PUT | `/api/tasks/{id}` | Update a task | 200 |
| DELETE | `/api/tasks/{id}` | Delete a task | 204 |

Example request body:

```json
{
  "title": "Prepare for CodeVita",
  "status": "TODO"
}
```

Use Postman or curl to try the endpoints. Example:

```bash
curl -X POST http://localhost:8080/api/tasks \
  -H "Content-Type: application/json" \
  -d '{"title":"Prepare for CodeVita","status":"TODO"}'
```

## Automated tests included

There are **11 tests** across three test classes:

- `TaskServiceTest` — service behavior, repository interactions, not-found cases.
- `TaskControllerTest` — HTTP status codes and JSON responses using MockMvc.
- `TaskRepositoryTest` — JPA repository persistence using an in-memory test database.

Run only the tests:

```bash
mvn test
```

## GitHub Actions CI

The workflow is stored at `.github/workflows/ci.yml`. It runs on every push and pull request, checks out the code, configures Java 17, and executes `mvn -B clean test`.

### Publish it to GitHub

1. Extract this ZIP file.
2. Open the extracted folder in your IDE.
3. Run `mvn clean test` locally and confirm `BUILD SUCCESS`.
4. Create an empty GitHub repository named `task-manager-testing-cicd`.
5. From the project folder, run:

```bash
git init
git add .
git commit -m "Add Task Manager API with tests and CI"
git branch -M main
git remote add origin https://github.com/YOUR_USERNAME/task-manager-testing-cicd.git
git push -u origin main
```

6. Open the repository's **Actions** tab and open the latest **Java CI** run.
7. Wait for the workflow to finish. A green check mark means the pipeline passed.
8. Replace `USERNAME` and `REPO` in the badge URL above with your GitHub username and repository name, then commit and push the README change.

## Submission checklist

- [ ] `mvn clean test` succeeds locally.
- [ ] Project is pushed to GitHub.
- [ ] GitHub Actions run is green.
- [ ] README badge points to the correct repository.
- [ ] Repository link and screenshot of the green Actions run are ready to submit.

## Learning note

The service tests use Mockito to isolate `TaskService` from the database. The controller tests use `@WebMvcTest` and MockMvc to exercise HTTP routes without starting a real server. The repository test uses `@DataJpaTest` to verify persistence against the test database.
