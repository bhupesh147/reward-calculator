# Reward Management Service

A Spring Boot microservice that calculates customer reward points based on purchase transactions.

---

# Reward Rules

- 1 point for every dollar spent above $50
- 2 points for every dollar spent above $100

## Example

Purchase = `$120`

```text
50 points for amount between 50-100
20 × 2 = 40 points above 100

Total = 90 points
```

---

# Features

- RESTful APIs
- Reward point calculation
- Monthly reward aggregation
- Total reward calculation
- Transaction-wise reward details
- Configurable reward rules
- Exception handling
- Swagger API documentation
- H2 in-memory database
- Unit Testing
- Integration Testing
- Logging support
- Spring Profiles support

---

# Tech Stack

- Java 17
- Spring Boot 3.3.0
- Spring Data JPA
- Maven
- H2 Database
- Swagger OpenAPI
- JUnit 5
- Mockito

---

# Project Structure

```text
controller
service
repository
entity
dto
util
config
exception
```

---

# Configurable Reward Rules

Reward rules are externalized in `application.yml`.

```yaml
reward:
  rules:
    minimum-amount: 50
    first-threshold: 100
    first-threshold-points: 1
    second-threshold-points: 2
```

This makes the application flexible and future-ready.

---

# API Endpoint

## Get Customer Rewards

```http
GET /api/v1/rewards/customers/{customerId}
```

## Example

```http
GET /api/v1/rewards/customers/101
```

---

# Sample Response

```json
{
  "success": true,
  "data": {
    "customerId": 101,
    "customerName": "John Doe",
    "transactions": [
      {
        "amount": 120.0,
        "transactionDate": "2025-01-15",
        "rewardPoints": 90
      }
    ],
    "monthlyRewards": [
      {
        "month": "JANUARY",
        "points": 115
      }
    ],
    "totalPoints": 365
  },
  "timestamp": "2026-05-29T18:25:05"
}
```

---

# Swagger URL

```text
http://localhost:8080/swagger-ui/index.html
```

---

# H2 Console

```text
http://localhost:8080/h2-console
```

# Spring Profiles

Supported profiles:

- local
- dev
- prod

## Run with Profile

```bash
mvn spring-boot:run -Dspring-boot.run.profiles=dev
```

---

# Run Application

## Build

```bash
mvn clean install
```

## Start Application

```bash
mvn spring-boot:run
```

---

# Testing

Includes:

- Unit Testing
- Integration Testing
- MockMvc API Testing

---

# Future Enhancements

- MySQL/PostgreSQL support
- Docker & Kubernetes deployment
- Authentication & Authorization
- AWS deployment
- Redis caching
- Kafka integration

---

# Author

Bhoopesh Maurya