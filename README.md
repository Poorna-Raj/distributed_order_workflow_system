# OWS — Distributed Order Workflow System

A backend-focused distributed workflow project built using:

- Java + Spring Boot
- Go + Gin
- MySQL
- REST APIs
- Asynchronous service communication

This project was created to explore:

- workflow-oriented backend architecture
- asynchronous processing
- distributed service communication
- order lifecycle management
- inventory consistency
- event-driven thinking

---

# Architecture Overview

```mermaid
graph TD
    A[Client / UI] --> B[Spring Boot API
Order Management]

    B --> C[Go Event Service
Timer Worker]
    B --> D[(MySQL)]
```

---

# Main Concept

The system manages orders with expiration-based workflows.

When an order is created:

1. Stock is deducted
2. Order is marked as `PENDING`
3. Spring Boot schedules an expiration task
4. Go service starts an async timer
5. If payment is not completed before timeout:
   - order becomes `EXPIRED`
   - stock is restored

This simulates a real asynchronous distributed workflow.

---

# Features

## Product Management

- Create products
- Update products
- Delete products
- View products
- Inventory tracking

## Order Management

- Create orders
- Order lifecycle management
- Stock deduction
- Stock restoration
- Order cancellation
- Order expiration
- Status validation

## Asynchronous Event Processing

- Distributed timer service using Go
- Async expiration callbacks
- Service-to-service communication
- Delayed workflow execution

---

# Technologies Used

## Backend API

- Java 17
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Lombok

## Event Service

- Go
- Gin

## Tools

- Maven
- Postman
- Git

---

# Order Lifecycle

```mermaid
stateDiagram-v2
    [*] --> PENDING

    PENDING --> PAID
    PAID --> COMPLETED

    PENDING --> CANCELLED
    PENDING --> EXPIRED
```

---

# Workflow Example

## Order Creation

```mermaid
sequenceDiagram
    participant Client
    participant SpringBoot
    participant GoService
    participant DB as MySQL

    Client->>SpringBoot: Create Order
    SpringBoot->>DB: Validate & Deduct Stock
    SpringBoot->>DB: Save Order (PENDING)
    SpringBoot->>GoService: Schedule Expiration
    GoService-->>SpringBoot: Timer Scheduled
```

## Expiration Flow

```mermaid
sequenceDiagram
    participant GoService
    participant SpringBoot
    participant DB as MySQL

    GoService->>SpringBoot: Expire Order Callback
    SpringBoot->>DB: Check Order Status

    alt Order is still PENDING
        SpringBoot->>DB: Restore Stock
        SpringBoot->>DB: Update Status to EXPIRED
    else Order already PAID
        SpringBoot-->>GoService: Ignore Expiration
    end
```

---

# Project Structure

```text
ows/
├── backend/
│   ├── src/main/java/com/abbys/ows
│   │   ├── config/
│   │   ├── controller/
│   │   ├── data/
│   │   │   ├── order/
│   │   │   ├── orderItem/
│   │   │   └── product/
│   │   ├── exception/
│   │   └── service/
│   └── pom.xml
│
├── services/
│   └── event-service/
│       ├── cmd/api/
│       ├── internal/
│       │   ├── handlers/
│       │   └── services/
│       └── go.mod
│
└── README.md
```

---

# API Endpoints

## Product Endpoints

| Method | Endpoint         | Description       |
| ------ | ---------------- | ----------------- |
| POST   | `/products`      | Create product    |
| GET    | `/products`      | Get all products  |
| GET    | `/products/{id}` | Get product by ID |
| PUT    | `/products/{id}` | Update product    |
| DELETE | `/products/{id}` | Delete product    |

---

## Order Endpoints

| Method | Endpoint              | Description         |
| ------ | --------------------- | ------------------- |
| POST   | `/orders`             | Create order        |
| GET    | `/orders`             | Get all orders      |
| GET    | `/orders/{id}`        | Get order by ID     |
| PATCH  | `/orders/{id}/status` | Update order status |
| POST   | `/orders/{id}/cancel` | Cancel order        |
| POST   | `/orders/{id}/expire` | Expire order        |
| DELETE | `/orders/{id}`        | Delete order        |

---

# Distributed System Concepts Used

This project intentionally explores several distributed system concepts:

- asynchronous workflows
- delayed task processing
- service-to-service communication
- lifecycle orchestration
- inventory consistency
- workflow validation
- state transitions
- eventual async actions

---

# Future Improvements

Possible future improvements:

- Redis-based scheduling
- Message queues (RabbitMQ / Kafka)
- Docker support
- JWT authentication
- Role-based access control
- Payment service
- Notification service
- WebSocket updates
- Retry handling
- Resilience patterns
- Observability and monitoring

---

# Learning Goals

This project was built primarily as a learning-focused backend architecture project to improve understanding of:

- enterprise backend structure
- modular architecture
- async workflows
- distributed communication
- backend consistency rules
- workflow-oriented system design

---

# Running the Project

## Spring Boot Backend

```bash
cd backend
mvn spring-boot:run
```

Runs on:

```text
http://localhost:8080
```

---

## Go Event Service

```bash
cd services/event-service
go run ./cmd/api
```

Runs on:

```text
http://localhost:8081
```

---

# Testing the Workflow

1. Create products
2. Create an order
3. Observe stock reduction
4. Wait for expiration timeout
5. Observe:
   - order status changes to EXPIRED
   - stock restoration

---

# Author

Built as a backend systems learning project focused on distributed workflow architecture and asynchronous processing.
