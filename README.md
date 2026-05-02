# 💸 Global Wallet API

[![Java Version](https://img.shields.io/badge/Java-26-orange.svg)](https://www.oracle.com/java/technologies/downloads/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.0.6-brightgreen.svg)](https://spring.io/projects/spring-boot)
[![Architecture](https://img.shields.io/badge/Architecture-Hexagonal-blue.svg)]()
[![Docker](https://img.shields.io/badge/Docker-Ready-blue.svg)](https://www.docker.com/)

An enterprise-grade multi-currency financial microservice designed for high-precision global transactions. This project demonstrates advanced software engineering principles, focusing on **Hexagonal Architecture (Ports and Adapters)**, Domain-Driven Design (DDD) patterns, and infrastructure automation.

---

## 🚀 Key Features

* **Atomic Multi-Currency Transfers:** Ensures data consistency across global accounts using Spring's `@Transactional` management.
* **Financial Precision:** Implemented with `BigDecimal` and `Currency` (ISO 4217) to prevent floating-point arithmetic errors.
* **Automated Cross-Currency Conversion:** Strategy-based converter logic that handles transactions between different currency types (e.g., USD to EUR).
* **Hexagonal Architecture:** Strict separation of business logic (Domain) from technical details (Infrastructure), ensuring high testability and maintainability.
* **Infrastructure as Code:** Fully containerized PostgreSQL environment integrated with Spring Boot Docker Compose Support.
* **Global Exception Handling:** Centralized error management providing professional RESTful responses for business rule violations.

---

## 🏗️ Architecture Overview

The project follows the **Hexagonal Architecture** (Ports and Adapters) pattern to ensure the domain remains "clean" and framework-independent:

1.  **Domain Layer:** Core business entities (Account, Money) and Repository Interfaces. Zero external dependencies.
2.  **Application Layer:** Use cases (TransferService) orchestrating the interaction between domain and persistence.
3.  **Infrastructure Layer:** External adapters, including PostgreSQL persistence (JPA), REST Controllers, and external service mocks.



---

## 🛠️ Tech Stack

* **Language:** Java 26
* **Framework:** Spring Boot 4.0.6
* **Persistence:** Spring Data JPA / Hibernate 7
* **Database:** PostgreSQL (Dockerized)
* **Containerization:** Docker & Docker Compose
* **Testing:** JUnit 5, Mockito
* **Utility:** Lombok, Jakarta Validation

---

## 🚦 Getting Started

### Prerequisites
* Java 26 JDK
* Docker Desktop
* IntelliJ IDEA (Recommended)

### Execution
Thanks to **Spring Boot Docker Compose Support**, the database spins up automatically when the application starts.

1.  **Clone the repository:**
    ```bash
    git clone [https://github.com/your-username/global-wallet-api.git](https://github.com/your-username/global-wallet-api.git)
    ```
2.  **Run the application:**
    Open the project in your IDE and run `GlobalWalletApiApplication.java` or use the Maven wrapper:
    ```bash
    ./mvnw spring-boot:run
    ```

---

## 🧪 Testing the API

You can use the built-in IntelliJ HTTP Client file (`testes.http`) included in the repository.

### 1. Create a Sender Account (USD)
```http
POST /api/v1/transfers/accounts
Content-Type: application/json

{
  "ownerName": "John Doe",
  "amount": 1000.00,
  "currency": "USD"
}
```
### 2. Create a Receiver Account (EUR)
```
POST /api/v1/transfers/accounts
Content-Type: application/json

{
  "ownerName": "Jane Smith",
  "amount": 0.00,
  "currency": "EUR"
}
```
### 3. Execute International Transfer
```
POST /api/v1/transfers
Content-Type: application/json

{
  "fromAccountId": "SENDER_UUID",
  "toAccountId": "RECEIVER_UUID",
  "amount": 100.00,
  "currency": "USD"
}
```
### 📈 Future Enhancements

**[ ] Integration with live Exchange Rate APIs (Fixer.io / OpenExchangeRates).**

**[ ] Authentication and Authorization with Spring Security & JWT.**

**[ ] Event-driven notifications using RabbitMQ or Kafka.**

**[ ] Comprehensive Integration Tests with Testcontainers.**