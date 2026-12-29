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

## Verification
Automated service and MockMvc test files are included. Build/test results and live API checks will be recorded after execution. No screenshots are claimed before a real run.
## Verification
Verified on 28 Dec 2026 with Maven 3.9.9 and Java 25.0.1 (compiled with `--release 21`).

- `mvn test`: **BUILD SUCCESS** — 10 service and MockMvc tests, 0 failures.
- Live HTTP checks: list 200; missing student 404; valid create 201; duplicate email 409; invalid marks 400; blank name/malformed email 400.
- Screenshots remain pending genuine Postman captures. None have been fabricated.


Genuine live API response: [screenshots/day-04-validation-api.png](screenshots/day-04-validation-api.png).
