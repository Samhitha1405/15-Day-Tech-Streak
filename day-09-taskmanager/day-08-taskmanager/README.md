A Spring Boot REST API built with in-memory storage (`CopyOnWriteArrayList` + `AtomicLong`) supporting full CRUD operations.
##Endpoints
`GET /hello` -Heath/ello check(`200 OK`)
`GET /api/tasks` - List all tasks(`200 OK`)
`GET /api/tasks/{id}` -Get a task by ID (`200 OK` / `404 Not Found`)
`POST /api/tasks` -Create a new task (`201 Created`)
`PUT /api/tasks/{id}`-Update an existing task (`200 OK` / `404 Not Found`)
`DELETE /api/tasks/{id}` - Delete a task (`204 No Content` / `404 Not Found`)
##Run Locally
```bash
mvn spring-boot:run
