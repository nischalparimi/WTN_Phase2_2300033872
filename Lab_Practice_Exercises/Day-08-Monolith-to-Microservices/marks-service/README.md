# Marks Service (port 8083)

Independent Spring Boot application with its own Spring Data JPA repository and H2 file database at `data/marks_service`.

Run `mvn test` then `mvn spring-boot:run` from this folder. CRUD endpoints: `/marks`, `/marks/{id}`. Each mark stores student and course IDs without calling the other services; network communication is introduced in Lab 09. The test profile uses an isolated in-memory H2 database. Data files are ignored by Git.
