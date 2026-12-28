# Student Service (port 8081)

Independent Spring Boot application with its own Spring Data JPA repository and H2 file database at `data/student_service`.

Run `mvn test` then `mvn spring-boot:run` from this folder. CRUD endpoints: `/students`, `/students/{id}`. The test profile uses an isolated in-memory H2 database. Data files are ignored by Git.
