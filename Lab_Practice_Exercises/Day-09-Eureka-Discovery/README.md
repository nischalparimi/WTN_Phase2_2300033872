# Backend Lab 09: Eureka Discovery Server

## Objective

Run a Spring Cloud Netflix Eureka registry and register the Student, Course, and Marks services from Lab 08. This demonstrates service discovery: each service announces its network address to the registry instead of requiring callers to maintain a fixed service list.

## Stack and configuration

- Java 21 language target, Spring Boot 3.5.15, Spring Cloud 2025.0.3.
- Eureka server listens on `http://localhost:8761` and does not register itself.
- Lab 08 services are Eureka clients, use their `spring.application.name` as service IDs, and advertise their IP addresses.
- Service test configurations disable Eureka so the unit/integration tests do not need a running registry.
- Student Service has an OpenFeign `CourseClient` addressed by the Eureka service ID `course-service`. Spring Cloud LoadBalancer resolves that ID to a healthy registered Course Service instance.

## Run the lab

Use Java 21 or newer and Maven 3.9+. Start the registry first from this folder:

```powershell
mvn test
mvn spring-boot:run
```

In three more terminals, run the Lab 08 projects:

```powershell
cd ../08-Monolith-to-Microservices/student-service
mvn spring-boot:run
```

Repeat for `course-service` and `marks-service`. The default ports are 8081, 8082, and 8083. If a port is occupied, override it with `-Dspring-boot.run.arguments=--server.port=8091` (or another free port).

Open `http://localhost:8761` for the dashboard. The registry API is `http://localhost:8761/eureka/apps`; request it with `Accept: application/json` to inspect registered services and status. Call `GET /students/course-catalog/{courseId}` on Student Service to retrieve a course through Feign and Eureka based load balancing; first create the course with `POST /courses` or use an existing course ID.

## Verification

Verified on 28 Dec 2026 with Java 25.0.1 and Maven 3.9.9. The Eureka server test passed (1 test, 0 failures); Student Service tests passed (2 tests, 0 failures). Live verification showed `STUDENT-SERVICE`, `COURSE-SERVICE`, and `MARKS-SERVICE` each registered with status `UP`. Their list endpoints returned HTTP 200 at `/students`, `/courses`, and `/marks`. A course created through Course Service was fetched through Student Service's Feign client by service ID and returned the expected course name and credits. The workstation has an existing listener on port 8081, so Student Service was started on 8091 for this check. The Eureka dashboard returned HTTP 200.


Live registry screenshot: screenshots/day-09-eureka-dashboard.png.

## Problem Statement

The independent services need a registry so callers can locate service instances without hard-coded host addresses.

## Technologies Used

Java 21 target; Spring Boot; Spring Cloud Netflix Eureka; OpenFeign; Maven.

## Implementation Details

- Java 21 language target, Spring Boot 3.5.15, Spring Cloud 2025.0.3.
- Eureka server listens on `http://localhost:8761` and does not register itself.
- Lab 08 services are Eureka clients, use their `spring.application.name` as service IDs, and advertise their IP addresses.
- Service test configurations disable Eureka so the unit/integration tests do not need a running registry.
- Student Service has an OpenFeign `CourseClient` addressed by the Eureka service ID `course-service`. Spring Cloud LoadBalancer resolves that ID to a healthy registered Course Service instance.

## Project Structure

- pom.xml
- src/
- src/main/
- src/test/
- src/main/java/
- src/main/resources/
- src/test/java/

## Steps to Execute

Use the existing run/setup sections in this order: [Run the lab](#run-the-lab). They retain the complete commands, configuration, and port notes.

## Expected Output

The Eureka dashboard shows the registered services and the Feign lookup returns the documented course record.

## Screenshots

[day-09-eureka-dashboard.png](screenshots/day-09-eureka-dashboard.png)

## Learning Outcomes

After completing this lab, the learner can explain and apply the behavior described by the objective and implementation sections.
