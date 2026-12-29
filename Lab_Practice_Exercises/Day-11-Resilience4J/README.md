# Backend Lab 11: Resilience4J Circuit Breaker

## Objective

Protect a discovery-based Course Service call with a Resilience4J circuit breaker. The demo can simulate downstream failures, returns a fallback, exposes the current state, and lets successful requests close the circuit after its HALF_OPEN probes.

## Concepts

- Count-based failure window of four calls.
- 50% failure threshold with a two-call minimum.
- Eight-second OPEN wait duration and two HALF_OPEN probe calls.
- CLOSED, OPEN, and HALF_OPEN states.
- Eureka and Spring Cloud LoadBalancer Course Service lookup.
- Fallback response when a call fails or the circuit is open.

## Requirements and startup

Use Java 21 or newer and Maven 3.9+. Start the Lab 09 Eureka server and Lab 08 Course Service. Then start this project:

```powershell
mvn test
mvn spring-boot:run
```

The demo listens on port 8085 and resolves `course-service` through Eureka.

## Try the circuit

Use a course ID that exists in Course Service (for example, the course created in Lab 10). Start from a clean CLOSED state:

```powershell
Invoke-RestMethod http://localhost:8085/demo/reset
```

Trigger two failures; each request returns a fallback and the breaker opens after the second failure:

```powershell
Invoke-RestMethod 'http://localhost:8085/demo/courses/33?simulateFailure=true'
Invoke-RestMethod 'http://localhost:8085/demo/courses/33?simulateFailure=true'
Invoke-RestMethod http://localhost:8085/demo/state
```

While OPEN, a normal lookup is rejected without calling Course Service and returns a fallback. After eight seconds the breaker automatically becomes HALF_OPEN. Make two successful calls to an existing course; after both probes succeed, the breaker returns to CLOSED:

```powershell
Start-Sleep -Seconds 9
Invoke-RestMethod http://localhost:8085/demo/state
Invoke-RestMethod http://localhost:8085/demo/courses/33
Invoke-RestMethod http://localhost:8085/demo/courses/33
Invoke-RestMethod http://localhost:8085/demo/state
```

The `simulateFailure=true` switch throws an exception before the downstream request, making the outage repeatable without stopping the Course Service.

## Verification

Verified on 28 Dec 2026 with Java 25.0.1 and Maven 3.9.9. The API test passed (1 test, 0 failures) and checked fallback, OPEN state, and rejection while open. Live checks observed CLOSED → OPEN → HALF_OPEN → CLOSED. Two successful Course Service probes were needed to leave HALF_OPEN, as configured. The Course lookup after recovery returned `Cloud Fundamentals` through Eureka and Spring Cloud LoadBalancer.


Live circuit screenshots: OPEN and CLOSED after two successful HALF_OPEN probes.

## Problem Statement

Calls to an unavailable downstream service need a bounded failure path and a recovery behavior.

## Technologies Used

Java 21 target; Spring Boot; Resilience4j; Maven.

## Implementation Details

- Count-based failure window of four calls.
- 50% failure threshold with a two-call minimum.
- Eight-second OPEN wait duration and two HALF_OPEN probe calls.
- CLOSED, OPEN, and HALF_OPEN states.
- Eureka and Spring Cloud LoadBalancer Course Service lookup.
- Fallback response when a call fails or the circuit is open.

## Project Structure

- pom.xml
- src/
- src/main/
- src/test/
- src/main/java/
- src/main/resources/
- src/test/java/

## Steps to Execute

Use the existing run/setup sections in this order: [Requirements and startup](#requirements-and-startup), [Try the circuit](#try-the-circuit). They retain the complete commands, configuration, and port notes.

## Expected Output

The downstream failure sequence opens the circuit and uses its fallback; successful probes permit recovery.

## Screenshots

[day-11-circuit-closed.png](screenshots/day-11-circuit-closed.png)
[day-11-circuit-open.png](screenshots/day-11-circuit-open.png)

## Learning Outcomes

- Count-based failure window of four calls.
- 50% failure threshold with a two-call minimum.
- Eight-second OPEN wait duration and two HALF_OPEN probe calls.
- CLOSED, OPEN, and HALF_OPEN states.
- Eureka and Spring Cloud LoadBalancer Course Service lookup.
