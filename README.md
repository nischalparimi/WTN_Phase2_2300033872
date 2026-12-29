# Wipro TalentNext Phase 2: Full Stack Lab Practice

**Student:** Parimi Nischal  
**Roll number:** 2300033872  
**College email:** 2300033872@kluniversity.in  
**GitHub:** [nischalparimi](https://github.com/nischalparimi)  
**Repository:** [WTN_Phase2_2300033872](https://github.com/nischalparimi/WTN_Phase2_2300033872)

## Project description

This repository holds the Wipro TalentNext Phase 2 hands-on exercises in the faculty's required Day 01–Day 32 order. Work proceeds sequentially. The individual capstone is reserved for a later phase and will begin only after the student explicitly confirms that all labs are complete.

## Repository layout

```text
WTN_Phase2_2300033872/
├── Lab_Practice_Exercises/
│   ├── Day-01-Spring-REST/
│   ├── Day-02-Spring-Data-JPA/
│   ├── Day-03-JPA-Advanced/
│   ├── Day-04-Exception-Handling/
│   ├── Day-05-Spring-Testing/
│   ├── Day-06-OpenAPI/
│   ├── Day-07-Microservices-Introduction/
│   ├── Day-08-Monolith-to-Microservices/
│   ├── Day-09-Eureka-Discovery/
│   ├── Day-10-Spring-Cloud-Gateway/
│   ├── Day-11-Resilience4J/
│   ├── Day-12-Apache-Kafka/
│   ├── Day-13-GenAI-Backend/
│   ├── Day-14-React-Introduction/
│   ├── Day-15-React-Components/
│   ├── Day-16-React-Props-State/
│   ├── Day-17-React-Events-Refs-Lifecycle/
│   ├── Day-18-React-Forms/
│   ├── Day-19-HOC-Render-Props/
│   ├── Day-20-Context-API-Router/
│   ├── Day-21-Routing-NodeJS/
│   ├── Day-22-React-Backend-Integration/
│   ├── Day-23-TypeScript-Fundamentals/
│   ├── Day-24-Angular-CLI/
│   ├── Day-25-Angular-Components-Binding/
│   ├── Day-26-Angular-Directives-Pipes/
│   ├── Day-27-Angular-Component-Communication/
│   ├── Day-28-Angular-Lifecycle/
│   ├── Day-29-Angular-Services-DI/
│   ├── Day-30-Angular-Routing-API/
│   ├── Day-31-Angular-Forms/
│   └── Day-32-Angular-Material/
└── Capstone_Project/  (reserved for the future phase)
```

Each Day folder has its own README. Genuine captured evidence is present across all 32 labs: live browser/API screenshots for Backend Days 01–12, React Days 14–22, and Angular Days 24–32, plus Maven test output for Backend Day 13 and build/runtime output for TypeScript Day 23. Database, API, and architecture exercises keep their SQL, Postman collections, and diagrams beside the related source.

## Technologies

- Java and Spring Boot with Maven, JUnit, Mockito, Spring Cloud, Resilience4j, and Kafka.
- MySQL and Docker for database and broker exercises.
- JavaScript, React, Vite, Node.js, and npm.
- TypeScript and Angular CLI.
- Git and GitHub; Postman for API exercises.

## Environment and setup

Use the tool versions and project-specific commands in each Day README. The checked environment is Windows with Java 25.0.1, Node.js 22.19.0, npm 10.9.3, Git 2.51.0, Docker 28.4.0, and Maven 3.9.9 available in the local Maven wrapper cache. Java 21 remains the assignment target for Spring projects; Maven builds should use a JDK compatible with the individual `pom.xml`.

For a Java lab, open its folder in PowerShell and run `./mvnw.cmd test` when a Maven wrapper is present, or `mvn test` with Maven installed. For React or Angular labs, run `npm ci`, then the scripts documented in that lab's README. Configure database connection values through local environment variables; do not commit passwords or `.env` files.

## API and database exercises

Postman collections are kept under each relevant `postman/` folder. SQL setup and verification scripts are kept under each database lab's `sql/` or `database/` folder. Start Docker services only with the compose file documented for that practical. See each lab README for ports, expected responses, and teardown instructions.

## Day-wise progress

| Day | Exercise | Status |
|---:|---|---|
| 01 | Spring REST | Recorded Surefire report: 9 tests passed; live API checks and screenshot captured |
| 02 | Spring Data JPA | Repository tests/MySQL verification passed; live API screenshot captured |
| 03 | JPA Advanced | Tests and MySQL-backed API passed; live screenshot captured |
| 04 | Exception Handling | Validation/error tests passed; live API screenshot captured |
| 05 | Spring Testing | JUnit/Mockito tests passed; live API screenshot captured |
| 06 | OpenAPI | OpenAPI tests passed; live Swagger UI screenshot captured |
| 07 | Microservices Introduction | Monolith tests passed; live student module screenshot captured |
| 08 | Monolith to Microservices | Three services tested/live checked; all three live API screenshots captured |
| 09 | Eureka Discovery | Three service IDs registered UP; live Eureka dashboard screenshot captured |
| 10 | Spring Cloud Gateway | Route tests/live CRUD passed; live discovery route screenshot captured |
| 11 | Resilience4J | Circuit states and fallback verified live; OPEN/CLOSED screenshots captured |
| 12 | Apache Kafka | Producer/topic/consumer verified live; consumer screenshot captured |
| 13 | GenAI Backend | Tests and generated SQL verified; Maven output screenshot captured |
| 14 | React Introduction | Implemented and verified |
| 15 | React Components | Implemented and verified |
| 16 | React Props and State | Implemented and verified |
| 17 | React Events, Refs, Lifecycle | Implemented and verified |
| 18 | React Forms | Implemented and verified |
| 19 | HOC and Render Props | Implemented and verified |
| 20 | Context API and Router | Implemented and verified |
| 21 | Routing and Node.js | Implemented and verified |
| 22 | React Backend Integration | Implemented; Spring API integration verified |
| 23 | TypeScript Fundamentals | Build and runtime verified; output screenshot captured |
| 24 | Angular CLI | Implemented; build, tests, and browser output verified |
| 25 | Angular Components and Binding | Implemented; build and 7 tests passed; browser screenshot captured |
| 26 | Angular Directives and Pipes | Implemented; build and 7 tests passed; browser screenshot captured |
| 27 | Angular Component Communication | Implemented; build and 7 tests passed; browser screenshot captured |
| 28 | Angular Lifecycle | Implemented; build and 7 tests passed; browser screenshot captured |
| 29 | Angular Services and DI | Implemented; build and 9 tests passed; browser screenshot captured |
| 30 | Angular Routing and API | Implemented; build and 8 tests passed; live MySQL API proxy verified; browser screenshot captured |
| 31 | Angular Forms | Implemented; build and 7 tests passed; live API POST verified; browser screenshot captured |
| 32 | Angular Material | Implemented; build and 8 tests passed; live API CRUD verified; browser screenshot captured |

The status table is updated only after implementation and verification. The detailed reports and test instructions are in each Day README.

## Submission repository

The local folder remains `WTN-FullStack-Lab-Exercises`; its Git branch is `main`. The configured `origin` is `https://github.com/nischalparimi/WTN_Phase2_2300033872.git`. The repository was checked and had no remote commits before setup. Git author identity is set locally to Parimi Nischal (`2300033872@kluniversity.in`).

## Capstone phase

`Capstone_Project/README.md` reserves the future location. Capstone status: **Pending** until the student explicitly authorizes Phase 2 after all 32 labs are complete. No capstone application source is part of this lab phase.
