# Course Service (port 8082)

Independent Spring Boot application with its own Spring Data JPA repository and H2 file database at `data/course_service`.

Run `mvn test` then `mvn spring-boot:run` from this folder. CRUD endpoints: `/courses`, `/courses/{id}`. The test profile uses an isolated in-memory H2 database. Data files are ignored by Git.
