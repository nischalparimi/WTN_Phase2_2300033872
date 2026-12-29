# Backend Lab 05: Testing and Mocking

## Objective
Test student-service logic with JUnit and Mockito, and exercise REST mappings with MockMvc.

## Concepts covered
JUnit 5, Mockito `@Mock` and `@InjectMocks`, `when(...).thenReturn(...)`, `verify(...)`, exception assertions, and `@WebMvcTest` with MockMvc.

## Requirements
JDK 21 (current workstation JDK 25), Maven 3.9+, and Postman (optional).

## Run tests and API

```powershell
mvn test
mvn spring-boot:run
```

The in-memory API listens at `http://localhost:8085`. Import `postman/Student-Testing.postman_collection.json` for manual endpoint checks.

## Test coverage

- Service unit tests: list, create, retrieve, not-found, and delete behavior with a mocked repository.
- Controller MockMvc tests: list, by-ID, missing ID, POST, and DELETE status/JSON behavior.

## Verification Scope
The recorded Maven test results and live API checks are listed in Verification.
## Verification
Verified on 28 Dec 2026 with Maven 3.9.9 and Java 25.0.1 (compiled with `--release 21`).

- `mvn test`: **BUILD SUCCESS** — 10 JUnit/Mockito/MockMvc tests, 0 failures.
- Live API checks: GET list 200, POST 201, and missing student 404.
- A genuine live API screenshot is linked in Screenshots.


Genuine live API response: screenshots/day-05-student-tests-api.png.

## Problem Statement

Service behavior and HTTP endpoints need automated tests that isolate collaborators and check responses.

## Technologies Used

Java 21 target; Spring Boot; Maven; JUnit 5; Mockito; MockMvc.

## Implementation Details

Service unit tests and controller tests use mocks and MockMvc to check the behaviors listed in Test coverage.

## Project Structure

- pom.xml
- src/main/java/
- src/main/resources/
- src/test/java/
- postman/

## Steps to Execute

Use the existing run/setup sections in this order: [Run tests and API](#run-tests-and-api). They retain the complete commands, configuration, and port notes.

## Expected Output

The documented Maven suite exercises service and controller behavior; the listed API requests can be used for manual checks.

## Screenshots

[day-05-student-tests-api.png](screenshots/day-05-student-tests-api.png)

## Learning Outcomes

- Separate unit and web-layer tests
- use Mockito to control dependencies
- assert HTTP status and response data.
