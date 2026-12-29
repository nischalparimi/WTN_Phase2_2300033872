# Backend Lab 12: Apache Kafka

## Objective

Publish student registration events from a Student Service and consume them in a separate Marks Service using the Kafka topic `student-events`.

## Concepts

- Single-node Apache Kafka in KRaft mode.
- Topic creation with one partition and one replica for local practice.
- Spring Kafka producer with JSON serialization and student ID keys.
- Consumer group `marks-service`, JSON deserialization, and event handling.
- HTTP producer API and consumer inspection API.

## Requirements and startup

Use Java 21 or newer, Maven 3.9+, and Docker Desktop. From this folder, start Kafka and wait until it is healthy:

```powershell
docker compose up -d
docker compose ps
```

Start the Marks consumer first, then the Student producer, each in its own VS Code terminal:

```powershell
cd marks-service
mvn test
mvn spring-boot:run
```

```powershell
cd student-service
mvn test
mvn spring-boot:run
```

The producer listens on port 8086; the consumer listens on 8087. Kafka listens on port 9092. Stop the apps with Ctrl+C. Stop the Kafka broker with `docker compose down`; this removes the container and its local broker data.

## Publish and inspect an event

Send a registration to the Student Service:

```powershell
$event = @{ studentId = 4201; studentName = 'Mina Das'; email = 'mina@example.com'; department = 'Computer Science' } | ConvertTo-Json
Invoke-RestMethod -Method Post -Uri 'http://localhost:8086/students' -ContentType 'application/json' -Body $event
```

The producer returns HTTP 202 after Kafka acknowledges the send. Inspect events processed by the Marks consumer:

```powershell
Invoke-RestMethod http://localhost:8087/student-events
```

The Kafka CLI can verify topic creation:

```powershell
docker exec wtn-kafka /opt/kafka/bin/kafka-topics.sh --bootstrap-server localhost:9092 --list
```

Import `postman/Student-Events.postman_collection.json` for the same producer and consumer requests.

## Verification

Verified on 28 Dec 2026 with Java 25.0.1, Maven 3.9.9, and Apache Kafka Docker image 4.1.2. Student producer and Marks listener tests passed (1 test each). Live POST returned HTTP 202; the event appeared at the Marks consumer endpoint with the expected student ID, name, email, and department. Kafka listed the `student-events` topic. Apache documents the JVM Docker image and default local broker port in its [Kafka Docker guide](https://kafka.apache.org/41/getting-started/docker/); Spring Boot's Kafka JSON serializer and deserializer settings are covered in its [Kafka reference](https://docs.spring.io/spring-boot/3.5/reference/messaging/kafka.html).


Live consumer output after publishing a test event: screenshots/day-12-consumer-events.png. The Kafka student-events topic was listed from the broker.

## Problem Statement

A student registration must be published as an event that a separate service can consume asynchronously.

## Technologies Used

Java 21 target; Spring Boot; Spring Kafka; Apache Kafka; Docker Compose; Maven.

## Implementation Details

- Single-node Apache Kafka in KRaft mode.
- Topic creation with one partition and one replica for local practice.
- Spring Kafka producer with JSON serialization and student ID keys.
- Consumer group `marks-service`, JSON deserialization, and event handling.
- HTTP producer API and consumer inspection API.

## Project Structure

- compose.yaml
- marks-service/
- marks-service/pom.xml
- marks-service/src/main/
- marks-service/src/test/
- postman/
- student-service/
- student-service/pom.xml
- student-service/src/main/
- student-service/src/test/

## Steps to Execute

Use the existing run/setup sections in this order: [Requirements and startup](#requirements-and-startup), [Publish and inspect an event](#publish-and-inspect-an-event). They retain the complete commands, configuration, and port notes.

## Expected Output

A published student registration event is received by the marks-service consumer with its documented fields.

## Screenshots

[day-12-consumer-events.png](screenshots/day-12-consumer-events.png)

## Learning Outcomes

- Single-node Apache Kafka in KRaft mode.
- Topic creation with one partition and one replica for local practice.
- Spring Kafka producer with JSON serialization and student ID keys.
- Consumer group `marks-service`, JSON deserialization, and event handling.
- HTTP producer API and consumer inspection API.
