# Backend Lab 04: Exception Handling and Validation

## Objective
Validate student requests and return consistent HTTP errors for not-found, duplicate email, invalid marks, and bean-validation failures.

## Concepts covered
`@Valid`, Jakarta Bean Validation, `@RestControllerAdvice`, `@ExceptionHandler`, custom runtime exceptions, and structured API error responses.

## Requirements
JDK 21 (current workstation JDK is 25), Maven 3.9+, and Postman.

## Run and test
From this folder:

```powershell
mvn test
mvn spring-boot:run
```

The in-memory API listens at `http://localhost:8084`. Import `postman/Student-Validation.postman_collection.json`.

## Validation and expected errors

- Blank student name, department, or email, and malformed email: HTTP 400 from `@Valid`.
- Marks below 0 or above 100: HTTP 400 with the `InvalidMarksException` message.
- Duplicate email: HTTP 409.
- Unknown student ID: HTTP 404.
- Successful create: HTTP 201; delete: HTTP 204.

All errors use an `ApiError` response containing timestamp, status, error, message, and request path.

## Verification Scope
Automated service and MockMvc tests are included; recorded Maven and live API results follow.
## Verification
Verified on 29 Dec 2026 with JDK 21.0.8, Maven 3.9.9, and Spring Boot 3.5.6.

- `mvn -B verify` completed with `BUILD SUCCESS`; all 10 tests passed (6 controller and 4 service) with 0 failures, errors, or skips. The executable JAR was packaged.
- The in-memory application started on port 8084. `GET /students` returned the two seeded students (200); a valid create returned 201, a valid update returned 200, and delete returned 204.
- `StudentNotFoundException` returned a structured `ApiError` with HTTP 404. `DuplicateStudentException` returned a structured `ApiError` with HTTP 409. `InvalidMarksException` returned HTTP 400 with its custom message for marks -1 and 101.
- Bean validation rejected a blank name, blank department, and malformed email with HTTP 400 and field details. Invalid marks on update also returned HTTP 400. Deleting a missing student returned HTTP 404.
- The temporary student was deleted after the checks. The existing screenshot in `screenshots/day-04-validation-api.png` was reviewed and its two seeded students match the live list response.

## Problem Statement

Invalid student requests and missing records should produce consistent HTTP errors with validation details.

## Technologies Used

Java 21 target; Spring Boot; Spring Web; Bean Validation; Maven; JUnit; MockMvc.

## Implementation Details

Validation constraints and centralized exception handling map invalid input and domain errors to the responses documented in Validation and expected errors.

## Project Structure

- pom.xml
- src/main/java/
- src/main/resources/
- src/test/java/
- postman/

## Steps to Execute

Use the existing run/setup sections in this order: [Run and test](#run-and-test). They retain the complete commands, configuration, and port notes.

## Expected Output

Valid requests follow the controller contract; invalid fields and missing records produce the documented error responses.

## Screenshots

[day-04-validation-api.png](screenshots/day-04-validation-api.png)

## Learning Outcomes

- Apply bean validation
- map exceptions to HTTP status codes
- test success and error paths with MockMvc.
