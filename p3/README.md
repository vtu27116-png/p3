# Job Portal Management System

Spring Boot Job Portal Management System using Spring MVC, Spring Data JPA, Spring Security, Thymeleaf, and MySQL.

## Tech Stack

- Spring Boot 3
- Spring MVC
- Spring Data JPA
- Spring Security
- Thymeleaf
- MySQL
- Maven
- Java 17

## Project Structure

```text
src/main/java/com/example/jobportal/
  controller/
  controller/api/
  service/
  repository/
  entity/
  config/
  exception/

src/main/resources/
  templates/
  static/
  application.properties
  schema-mysql.sql
  data.sql
```

## Configuration

The app now supports environment-based database configuration so you do not need to edit source files for local setup.

```properties
JOB_PORTAL_DB_URL=jdbc:mysql://localhost:3306/job_portal_db_clean?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC
JOB_PORTAL_DB_USERNAME=root
JOB_PORTAL_DB_PASSWORD=your-password
```

The application also runs with `spring.jpa.open-in-view=false`, so view rendering no longer depends on lazy-loading a live Hibernate session.

## MySQL Setup

1. Install MySQL and create a database user if needed.
2. Open `src/main/resources/schema-mysql.sql`.
3. Run the script in MySQL Workbench or the MySQL CLI.
4. Set the `JOB_PORTAL_DB_*` environment variables if your credentials differ from the local defaults.
5. Optional: leave `data.sql` enabled to auto-load demo users, jobs, and applications on startup.

Default local database properties:

```properties
JOB_PORTAL_DB_URL=jdbc:mysql://localhost:3306/job_portal_db_clean?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC
JOB_PORTAL_DB_USERNAME=root
JOB_PORTAL_DB_PASSWORD=vijay2005
```

## Run In VS Code

1. Install Java Extension Pack in VS Code.
2. Install MySQL locally and ensure it is running.
3. Open this folder in VS Code.
4. Update MySQL username/password in `application.properties`.
5. Open a terminal in VS Code and run:

```bash
mvn spring-boot:run
```

6. Open `http://localhost:8081`.

## Tests

Run the regression suite with:

```bash
mvn test
```

The test suite uses an isolated H2 in-memory database and covers the student apply-to-dashboard flow plus the employer applicants page.

## Login Notes

- Register as `ROLE_STUDENT` to use the student dashboard.
- Register as `ROLE_EMPLOYER` to access the employer dashboard.
- Demo seed data loads from `src/main/resources/data.sql`.
- Seeded demo users are refreshed on startup so the documented sample password stays in sync.
- Sample password for all seeded users: `password`
- Seeded student login: `student@example.com`
- Seeded employer login: `employer@example.com`
- Additional employer login: `hr@technova.com`
- Seeded admin login: `admin@example.com`

If you want a completely clean demo database, run the schema script first or point `JOB_PORTAL_DB_URL` at a fresh schema.

## Demo Flow

1. Start the app with `mvn spring-boot:run`.
2. Log in as `employer@example.com` / `password` and review posted jobs.
3. Open applicants for a job and update candidate status.
4. Log in as `student@example.com` / `password` to browse jobs and track applications.

## Features

- Student registration and login
- Employer registration and login
- Profile management with resume upload
- Job posting and management
- Job search and filtering
- Job applications and status tracking
- Applicant shortlisting and rejection
- REST API endpoints for jobs and applications
