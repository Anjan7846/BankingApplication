# 📘 Banking Application - Documentation

## 🏦 Overview

This project is a **Banking Application** developed using **Java**, **Spring Boot**, **Spring Data JPA**, and **Lombok**. It performs all CRUD (Create, Read, Update, Delete) operations on bank account data and exposes REST APIs for client interaction.

The application uses an **H2 in-memory database** for demonstration and testing purposes. It can be easily configured to work with databases like MySQL or PostgreSQL.

---

## ⚙️ Tech Stack

| Layer       | Technology                  |
| ----------- | --------------------------- |
| Language    | Java 11+                    |
| Framework   | Spring Boot 2.7.16          |
| ORM         | Spring Data JPA (Hibernate) |
| Annotations | Lombok                      |
| Database    | H2 (In-memory)              |
| Build Tool  | Maven                       |

---

## 🧩 Architecture

This application follows a **layered architecture**:

1. **Controller Layer** → Exposes REST APIs.
2. **Service Layer** → Handles business logic and data transformations.
3. **Repository Layer** → Manages database operations via Spring Data JPA.
4. **Model/Entity Layer** → Defines the data structure mapped to the database.
5. **Exception Layer** → Handles custom exceptions and HTTP error responses.

```
Client → Controller → Service → Repository → Database
```

---

## 🗂️ Project Structure

```
com.example.banking
├── BankingApplication.java           # Main Spring Boot class
├── controller
│   └── AccountController.java        # REST endpoints
├── dto
│   └── AccountDTO.java               # Data Transfer Object
├── exception
│   └── ResourceNotFoundException.java# Custom exception
├── model
│   └── Account.java                  # Entity class
├── repository
│   └── AccountRepository.java        # JPA repository
└── service
    └── AccountService.java           # Business logic layer
```

---

## 🧱 Database Schema

**Table:** `accounts`

| Column       | Type      | Description                       |
| ------------ | --------- | --------------------------------- |
| id           | Long      | Primary key (auto-generated)      |
| owner_name   | String    | Account holder's name             |
| account_type | String    | Type of account (SAVINGS/CURRENT) |
| balance      | Decimal   | Account balance                   |
| created_at   | Timestamp | Account creation time             |

---

## 🚀 REST Endpoints

### 1️⃣ Create Account

**POST** `/api/accounts`

**Request Body:**

```json
{
  "ownerName": "Anjan",
  "accountType": "SAVINGS",
  "balance": 1000.00
}
```

**Response:** `201 Created`

```json
{
  "id": 1,
  "ownerName": "Anjan",
  "accountType": "SAVINGS",
  "balance": 1000.00
}
```

---

### 2️⃣ Get All Accounts

**GET** `/api/accounts`

**Response:** `200 OK`

```json
[
  {
    "id": 1,
    "ownerName": "Anjan",
    "accountType": "SAVINGS",
    "balance": 1000.00
  }
]
```

---

### 3️⃣ Get Account by ID

**GET** `/api/accounts/{id}`

**Example:** `/api/accounts/1`

**Response:** `200 OK`

```json
{
  "id": 1,
  "ownerName": "Anjan",
  "accountType": "SAVINGS",
  "balance": 1000.00
}
```

If not found → `404 Not Found`

```json
{
  "timestamp": "...",
  "status": 404,
  "error": "Not Found",
  "message": "Account not found with id 1"
}
```

---

### 4️⃣ Update Account

**PUT** `/api/accounts/{id}`

**Request Body:**

```json
{
  "ownerName": "Anjan Pradhan",
  "accountType": "SAVINGS",
  "balance": 1500.00
}
```

**Response:** `200 OK`

```json
{
  "id": 1,
  "ownerName": "Anjan Pradhan",
  "accountType": "SAVINGS",
  "balance": 1500.00
}
```

---

### 5️⃣ Delete Account

**DELETE** `/api/accounts/{id}`

**Response:** `204 No Content`

---

## 🧰 Configuration

**application.properties**

```properties
spring.datasource.url=jdbc:h2:mem:bankdb;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE
spring.datasource.username=sa
spring.datasource.password=
spring.datasource.driverClassName=org.h2.Driver
spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
spring.h2.console.enabled=true
spring.h2.console.path=/h2-console
spring.jpa.hibernate.ddl-auto=update
server.port=8080
```

Access H2 console at: [http://localhost:8080/h2-console](http://localhost:8080/h2-console)

---

## 🧮 Sample CURL Commands

**Create Account**

```bash
curl -X POST http://localhost:8080/api/accounts \
  -H "Content-Type: application/json" \
  -d '{"ownerName":"Anjan","accountType":"SAVINGS","balance":1000.00}'
```

**Get All Accounts**

```bash
curl http://localhost:8080/api/accounts
```

**Get Account by ID**

```bash
curl http://localhost:8080/api/accounts/1
```

**Update Account**

```bash
curl -X PUT http://localhost:8080/api/accounts/1 \
  -H "Content-Type: application/json" \
  -d '{"ownerName":"Anjan Pradhan","accountType":"SAVINGS","balance":1500.00}'
```

**Delete Account**

```bash
curl -X DELETE http://localhost:8080/api/accounts/1
```

---

## 🧠 Key Concepts Used

* **Spring Boot**: Auto-configuration and dependency injection.
* **Lombok**: Reduces boilerplate (Getters, Setters, Builders, etc.).
* **Spring Data JPA**: Simplified database interaction with repository abstraction.
* **DTO Pattern**: Data transfer between layers.
* **Exception Handling**: Custom `ResourceNotFoundException` with `@ResponseStatus`.
* **Transactional Operations**: Ensures data consistency.

---

## 🛠️ Next Enhancements

* Add authentication and authorization using **Spring Security**.
* Add pagination, sorting, and filtering for large data sets.
* Implement account transactions (Deposit, Withdraw, Transfer).
* Integrate with an external database (MySQL/PostgreSQL).
* Add global exception handling with `@ControllerAdvice`.

---

## 👨‍💻 Author

**Anjan Pradhan**
Java Developer | Spring Boot | Microservices | REST APIs | Cloud Enthusiast

---

## 🧾 License

This project is licensed under the MIT License – free to use and modify for learning and development.

---

✅ **Summary:**
This Spring Boot Banking Application demonstrates a clean and modular REST-based architecture with CRUD operations, DTO handling, and database integration — ideal as a base for production-ready financial systems.
