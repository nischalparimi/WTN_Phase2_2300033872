# Backend Lab 01: Spring REST API Fundamentals

## Objective
Build a small Spring Boot REST API to create, read, update and delete student records.

## Concepts covered
Spring Boot startup, REST controllers, HTTP methods and status codes, JSON request/response bodies, path variables, constructor dependency injection, bean validation, and an in-memory service.

## Requirements
- JDK 21 (the latest verification used JDK 21.0.8)
- Apache Maven 3.9 or newer
- VS Code with Extension Pack for Java and Spring Boot Extension Pack, or another Java IDE
- Postman (optional; curl.exe examples are included)

No MySQL setup is needed for Lab 01. Data is held in memory and resets when the app restarts.

## Run in PowerShell
From this folder:

```powershell
mvn spring-boot:run
```

The server listens at `http://localhost:8080` by default. Stop it with Ctrl+C. React Lab 09 runs the API on port 8090 and uses this controller's CORS allowance for the local Vite origin `http://localhost:5173`.

## API and manual testing

| Method | URL | Expected result |
|---|---|---|
| GET | `/students` | 200 and the initial two students |
| GET | `/students/1` | 200 and Asha Rao |
| GET | `/students/999` | 404 |
| POST | `/students` | 201 and a new student with an assigned ID |
| PUT | `/students/1` | 200 and the updated student |
| DELETE | `/students/1` | 204; repeating the delete returns 404 |

In Postman, select Body, then choose raw and JSON before sending:

```json
{"studentName":"Meera Shah","department":"Computer Science","email":"meera@example.com","marks":91}
```

For PUT, send the same shape with changed values to /students/1. POST and PUT reject missing names, departments, or emails; malformed email addresses; and marks outside 0 to 100 with HTTP 400.

An importable Postman collection is in `postman/Student-REST-API.postman_collection.json`.

## Expected output
`GET /students` returns a JSON array containing Asha Rao and Rahul Das. The POST response includes a generated `studentId` and status 201. A missing ID returns status 404.

## Test and Screenshot Evidence

The live API capture is linked in Verification below.

## Verification

Verified on 29 Dec 2026 with JDK 21.0.8, Maven 3.9.9, and Spring Boot 3.5.6. Maven 3.9.9 was run from the local Maven distribution because mvn is not on PATH.

- mvn -B verify: BUILD SUCCESS; 9 tests passed (6 controller and 3 service), with 0 failures, 0 errors, and 0 skipped. The executable Spring Boot JAR was packaged.
- The packaged JAR started successfully on port 8092. Port 8080 was already occupied; that process was left untouched.
- GET /students returned HTTP 200 with Asha Rao and Rahul Das. GET /students/1 returned 200; GET /students/999 returned 404.
- POST /students returned 201 and assigned ID 3. GET of the created student returned 200. PUT of the existing student returned 200; PUT of ID 999 returned 404. DELETE of the created student returned 204; subsequent GET and DELETE returned 404.
- POST validation cases for blank name, blank department, invalid email, marks 101, and marks -1 returned HTTP 400. PUT with invalid email also returned 400 and did not change the saved student. GET with a nonnumeric ID returned 400.
- An OPTIONS preflight from http://localhost:5173 returned 200 with Access-Control-Allow-Origin.
- The existing screenshot at screenshots/day-01-students-api.png was reviewed and shows the API JSON list with the two seeded students.

## Useful commands

```powershell
mvn test
mvn spring-boot:run
```

If port 8080 is occupied, run on another port:

```powershell
mvn spring-boot:run "-Dspring-boot.run.arguments=--server.port=8092"
```

JDK 21.0.8 and JDK 25.0.1 are installed. Maven 3.9.9 is available from the local Maven distribution, but mvn is not on PATH.

## Problem Statement

A student API needs CRUD operations that validate incoming records and distinguish a missing student from a valid request.

## Technologies Used

Java 21 target; Spring Boot; Spring Web; Maven; JUnit/MockMvc where present.

## Implementation Details

Spring Boot startup, REST controllers, HTTP methods and status codes, JSON request/response bodies, path variables, constructor dependency injection, bean validation, and an in-memory service.

## Project Structure

- pom.xml
- postman/
- src/
- src/main/
- src/test/
- src/main/java/
- src/main/resources/
- src/test/java/

## Steps to Execute

Use the existing run/setup sections in this order: [Run in PowerShell](#run-in-powershell). They retain the complete commands, configuration, and port notes.

## Screenshots

[day-01-students-api.png](screenshots/day-01-students-api.png)

## Learning Outcomes

Spring Boot startup, REST controllers, HTTP methods and status codes, JSON request/response bodies, path variables, constructor dependency injection, bean validation, and an in-memory service.
