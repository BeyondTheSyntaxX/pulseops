# PulseOps

PulseOps is an incident management project for tracking production incidents and operational risk. The current milestone establishes the Java backend, verifies its PostgreSQL connection at startup, and exposes a simple HTTP endpoint.

## Prerequisites

- JDK 21
- A running PostgreSQL instance. This project currently uses `localhost:5555`.
- PowerShell for the commands below. The project includes the Maven Wrapper.

## Run locally

1. As a PostgreSQL administrator, create a login named `pulseops_app` with a local password, then create a database named `pulseops` owned by that login. If PostgreSQL uses a different port on your machine, update `spring.datasource.url` in `backend/src/main/resources/application.properties` to match.
2. From the repository root, run the following. Enter the password for `pulseops_app` at the prompt. Keep the password out of source files.

   ```powershell
   Set-Location .\backend
   $dbPassword = Read-Host 'Enter the pulseops_app password' -AsSecureString
   $env:PULSEOPS_DB_PASSWORD = [System.Net.NetworkCredential]::new('', $dbPassword).Password
   .\mvnw.cmd spring-boot:run
   ```

3. Once the application starts, send a GET request to `http://localhost:8080/api/ping`. Expect HTTP `200 OK` and the following response.

   ```json
   {"status":"ok"}
   ```

   The endpoint verifies HTTP routing. Check the startup logs for Hikari's `Added connection` message to verify PostgreSQL connectivity.

## Backend

The backend uses Java 21, Spring Boot, Spring MVC, Spring Data JPA, and the PostgreSQL JDBC driver. The next milestone adds the incident data model and persistence.
