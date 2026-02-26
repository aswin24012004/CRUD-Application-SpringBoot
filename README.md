# 📖 ATM Backend API

This project is a **Spring Boot REST API** for managing books in an ATM backend system. It demonstrates CRUD operations with **Spring Data JPA**, **MySQL/H2**, and **Swagger/OpenAPI** documentation.

---

## 🚀 Features
- **Book CRUD API** (Create, Read, Update, Delete)
- **Spring Data JPA** with MySQL (production) and H2 (tests)
- **Swagger UI** for interactive API documentation
- **Postman Collection** for quick API testing
- **JUnit 5 + Mockito** for unit and integration testing

---

## ⚙️ Tech Stack
- Java 17
- Spring Boot 3.x
- Spring Data JPA
- MySQL (main database)
- H2 (test database)
- Swagger / OpenAPI (API documentation)
- JUnit 5 + Mockito (unit testing)

---

## 📌 API Documentation
Swagger UI is available at:

👉 [Swagger UI](http://localhost:8080/swagger-ui/index.html#/)

This provides interactive documentation for all endpoints.

---

## 📌 Postman Collection
You can import and test APIs using the Postman collection:

👉 [Postman Collection](https://web.postman.co/workspace/My-Workspace~dca9610a-765b-491d-83e0-c9307ef09811/collection/41402726-d2010825-6ded-4cda-b2aa-4b5478a53e66?action=share&source=copy-link&creator=41402726)

---

## 📌 Example Endpoints
- **Create Book** → `POST /api/book`
- **Get All Books** → `GET /api/book`
- **Get Book by ID** → `GET /api/book/{id}`
- **Update Book** → `PUT /api/book/{id}`
- **Delete Book** → `DELETE /api/book/{id}`

---

## 🧪 Running Tests
- Unit tests: `mvn test`
- Repository tests run against **H2** using `application-test.properties`.

---

## ▶️ How to Run
1. Clone the repository
   ```bash
   git clone https://github.com/your-username/atm-backend.git
   cd atm-backend


2. Configure application.properties for MySQL:

properties
 ```bash
spring.datasource.url=jdbc:mysql://localhost:3306/atm_db
spring.datasource.username=root
spring.datasource.password=yourpassword
spring.jpa.hibernate.ddl-auto=update

3. Run the application:

```bash
mvn spring-boot:run 
```

4. Access APIs at:

```Code
http://localhost:8080/api/book
```
5. Open Swagger UI at:

```Code
http://localhost:8080/swagger-ui/index.html#/
```
## 📝 License
This project is licensed under the MIT License. You are free to use, modify, and distribute it.
