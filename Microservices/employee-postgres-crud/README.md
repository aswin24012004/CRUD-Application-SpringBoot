# Employee CRUD - Spring Boot + PostgreSQL

A basic REST API demonstrating Create, Read, Update and Delete operations.

## Requirements

- Java 21
- Maven 3.6+
- PostgreSQL

## 1. Create the database

Run this in PostgreSQL (pgAdmin or psql):

```sql
CREATE DATABASE employee_db;
```

## 2. Configure database credentials

Open `src/main/resources/application.properties`.

Default local configuration:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/employee_db
spring.datasource.username=postgres
spring.datasource.password=postgres
```

Change the username and password to match your local PostgreSQL installation.

You can also set environment variables:

- `DB_URL`
- `DB_USERNAME`
- `DB_PASSWORD`
- `PORT` (optional; defaults to 8080)

Hibernate creates/updates the `employees` table automatically.

## 3. Run the application

From the project root:

```bash
mvn spring-boot:run
```

Or open the project in IntelliJ IDEA and run `EmployeeCrudApplication.java`.

Base URL: `http://localhost:8080`

## 4. API endpoints

| Operation | Method | URL |
|---|---|---|
| Create employee | POST | `/api/employees` |
| Get all employees | GET | `/api/employees` |
| Get employee by ID | GET | `/api/employees/{id}` |
| Update employee | PUT | `/api/employees/{id}` |
| Delete employee | DELETE | `/api/employees/{id}` |

### Create employee

`POST http://localhost:8080/api/employees`

Body (raw JSON):

```json
{
  "name": "Aswin",
  "email": "aswin@example.com",
  "department": "IT",
  "salary": 35000
}
```

### Get all employees

`GET http://localhost:8080/api/employees`

### Get employee by ID

`GET http://localhost:8080/api/employees/1`

### Update employee

`PUT http://localhost:8080/api/employees/1`

Body (raw JSON):

```json
{
  "name": "Aswin C",
  "email": "aswin.c@example.com",
  "department": "Development",
  "salary": 45000
}
```

### Delete employee

`DELETE http://localhost:8080/api/employees/1`

Returns HTTP `204 No Content` when deletion succeeds.

## Project structure

```text
src/main/java/com/example/employee/
├── EmployeeCrudApplication.java
├── controller/
│   └── EmployeeController.java
├── entity/
│   └── Employee.java
├── repository/
│   └── EmployeeRepository.java
└── service/
    └── EmployeeService.java
```

## Notes

- This is a basic learning project, not a production-hardened API.
- `ddl-auto=update` is convenient for local development. For production, use database migrations such as Flyway or Liquibase.
- The email column is unique.
