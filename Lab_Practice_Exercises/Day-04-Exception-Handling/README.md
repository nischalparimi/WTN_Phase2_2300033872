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
Verified on 28 Dec 2026 with Maven 3.9.9 and Java 25.0.1 (compiled with `--release 21`).

- `mvn test`: **BUILD SUCCESS** — 10 service and MockMvc tests, 0 failures.
- Live HTTP checks: list 200; missing student 404; valid create 201; duplicate email 409; invalid marks 400; blank name/malformed email 400.
- A genuine live API screenshot is linked in Screenshots.


Genuine live API response: screenshots/day-04-validation-api.png.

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
