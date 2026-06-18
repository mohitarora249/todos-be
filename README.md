# Task Management API

A simple Task Management REST API built using Spring Boot, Spring Data JPA, and H2 Database.

## Features

* Create a task
* Get a task by ID
* List tasks with pagination
* Filter tasks by status
* Update task details
* Update task status
* Delete a task

## Tech Stack

* Java 21
* Spring Boot
* Spring Data JPA
* H2 Database
* Lombok
* Maven

## Running the Application

### Clone the repository

```bash
git clone <repository-url>
cd task-management
```

### Start the application

```bash
mvn spring-boot:run
```

The application will start on:

```text
http://localhost:8080
```

## H2 Database Console

Access the H2 Console at:

```text
http://localhost:8080/h2-console
```

Use the following configuration:

```text
JDBC URL: jdbc:h2:mem:taskdb
Username: sa
Password:
```

## API Endpoints

### Create Task

```http
POST /api/v1/tasks
```

Request Body:

```json
{
  "title": "Learn Spring Boot",
  "description": "Build a task management API",
  "dueDate": "2026-06-30"
}
```

### Get Task By ID

```http
GET /api/v1/tasks/{id}
```

### Get All Tasks

```http
GET /api/v1/tasks?page=0&size=10
```

Filter by status:

```http
GET /api/v1/tasks?status=TODO
```

### Update Task

```http
PUT /api/v1/tasks/{id}
```

Request Body:

```json
{
  "title": "Learn Spring Boot Advanced",
  "description": "Complete CRUD implementation",
  "dueDate": "2026-07-01"
}
```

### Update Task Status

```http
PATCH /api/v1/tasks/{id}/status
```

Request Body:

```json
{
  "status": "DONE"
}
```

### Delete Task

```http
DELETE /api/v1/tasks/{id}
```

## Task Status Values

```text
TODO
IN_PROGRESS
DONE
```

## Project Structure

```text
src
└── main
    └── java
        └── com.mohit.task
            ├── controller
            ├── service
            ├── repository
            ├── entity
            ├── dto
            └── enums
```

## Future Improvements

* Bean Validation
* Global Exception Handling
* Swagger/OpenAPI Documentation
* PostgreSQL Support
* Unit and Integration Tests
* Authentication and Authorization

## Author

Mohit Arora
