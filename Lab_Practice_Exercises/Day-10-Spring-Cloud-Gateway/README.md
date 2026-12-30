# Backend Lab 10: Spring Cloud Gateway

## Objective

Provide one API entry point for the Student, Course, and Marks services. Gateway routes use Eureka service IDs and Spring Cloud LoadBalancer, so the gateway does not contain fixed service hostnames.

## Concepts

- Spring Cloud Gateway with WebFlux.
- Explicit path routes and `StripPrefix`.
- `lb://` service IDs resolved through Eureka and Spring Cloud LoadBalancer.
- Direct service calls compared with gateway calls.

## Requirements and startup

Use Java 21 or newer and Maven 3.9+. Start the Lab 09 Eureka server, then Student, Course, and Marks services using the commands in their Lab 08 README files. Start this gateway from this folder:

```powershell
mvn test
mvn spring-boot:run
```

Default ports are Eureka 8761, services 8081/8082/8083, and Gateway 8080. If a local port is occupied, override only that app's port. On the verification workstation, port 8081 is used by an existing nginx listener and port 8080 is also occupied, so Student Service was started on 8091 and Gateway on 8084:

```powershell
mvn spring-boot:run "-Dspring-boot.run.arguments=--server.port=8084"
```

The configured routes remove the leading `/api` segment and forward the rest of the path:

| Gateway path | Service ID | Forwarded path |
| --- | --- | --- |
| `/api/students/**` | `student-service` | `/students/**` |
| `/api/courses/**` | `course-service` | `/courses/**` |
| `/api/marks/**` | `marks-service` | `/marks/**` |

## Test

Run `mvn test` to check that all three discovery-based route definitions load. Import `postman/Gateway-Routes.postman_collection.json` and compare direct and gateway list calls. With the workstation overrides above, the direct Student URL is port 8091 and Gateway is port 8084; update the Postman collection variables if your ports differ. CRUD requests use the same base paths: `POST /api/students`, `GET/PUT/DELETE /api/students/{id}`, and corresponding `/api/courses` and `/api/marks` paths.

Expected response: each direct and gateway list request returns HTTP 200 with the same JSON body. An unregistered service produces a gateway 503 because the `lb://` route cannot resolve a healthy instance.

## Verification
Verified on 29 Dec 2026 with JDK 21.0.8, Maven 3.9.9, Spring Boot 3.5.15, and Spring Cloud 2025.0.3. **Status: PASS.**

- `mvn -B verify` completed with `BUILD SUCCESS`; the route test passed (1 test, 0 failures, errors, or skips). The executable JAR was packaged.
- Eureka and all three file-backed services started with schema validation enabled. Student Service used port 8091 because 8081 was occupied; Gateway used port 8084 because 8080 was occupied.
- Direct and Gateway list requests for Student, Course, and Marks each returned HTTP 200 with identical JSON bodies. Gateway CRUD returned create 201, get/update 200, and delete 204 for each service.
- Gateway routing through Student Service, Feign, Eureka, and Course Service returned the requested course. Temporary records were deleted; the original H2 row counts were restored (Student 1, Course 3, Marks 2).
- The existing screenshot in `screenshots/day-10-gateway-students.png` was reviewed and its student data matches the live direct and Gateway responses. It was not modified.
- The applications use existing H2 files; schema validation was used to avoid schema updates. Temporary inserts advanced identity sequences while preserving existing rows.

## Problem Statement

Clients need a single gateway entry point that routes requests to the registered student, course, and marks services.

## Technologies Used

Java 21 target; Spring Boot; Spring Cloud Gateway; Eureka; Maven.

## Implementation Details

- Spring Cloud Gateway with WebFlux.
- Explicit path routes and `StripPrefix`.
- `lb://` service IDs resolved through Eureka and Spring Cloud LoadBalancer.
- Direct service calls compared with gateway calls.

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

Use the existing run/setup sections in this order: [Requirements and startup](#requirements-and-startup). They retain the complete commands, configuration, and port notes.

## Expected Output

The gateway returns the same student, course, and marks responses as direct requests to those services.

## Screenshots

[day-10-gateway-students.png](screenshots/day-10-gateway-students.png)

## Learning Outcomes

- Spring Cloud Gateway with WebFlux.
- Explicit path routes and `StripPrefix`.
- `lb://` service IDs resolved through Eureka and Spring Cloud LoadBalancer.
- Direct service calls compared with gateway calls.
