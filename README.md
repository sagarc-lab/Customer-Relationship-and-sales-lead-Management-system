# Customer Relationship and Sales Lead Management System

Full-stack CRM project based on the supplied project specification.

## Technology
- Angular 17 (standalone components, Router, Reactive Forms, HttpClient)
- Java 17, Spring Boot 3.4.5, Spring Data JPA, Hibernate Validation
- MySQL 8+
- REST API base URL: http://localhost:8080/api

## Requirements
Install Java JDK 17+, Node.js 20+, MySQL 8+, and (optionally) IntelliJ IDEA / VS Code and Postman.

## Database setup
1. Start MySQL.
2. Open MySQL Workbench or a MySQL terminal.
3. Run `database/schema.sql`.
4. Open `backend/src/main/resources/application.properties`.
5. Set `spring.datasource.username` and `spring.datasource.password` to your local MySQL credentials.

## Start backend
Open a terminal in `backend`:
```bash
mvn spring-boot:run
```
Backend: http://localhost:8080
Health check: http://localhost:8080/api/companies

## Start frontend
Open a second terminal in `frontend`:
```bash
npm install
npm start
```
Open http://localhost:4200

## API endpoints
For each resource, CRUD endpoints are provided:
- `/api/companies`
- `/api/contacts`
- `/api/leads`
- `/api/activities`
- `/api/opportunities`

Each supports GET collection, GET by ID, POST, PUT by ID and DELETE by ID.

## Important
This is a learning project. Test all operations and enter your own local database password. No authentication/security module is included, matching the supplied brief. Do not commit database passwords or personal data to GitHub.
