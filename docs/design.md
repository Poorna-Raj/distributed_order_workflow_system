# Smart Order Workflow System

## Overview

The Smart Order Workflow System is a backend-focused workflow and order lifecycle management platform designed to simulate real-world enterprise backend architecture while remaining achievable for a solo developer.

The project focuses on:

- Modular backend architecture
- Event-driven workflows
- Asynchronous processing
- Service communication
- Order lifecycle management
- Basic systems design concepts

The system is NOT intended to be a full enterprise-scale microservices platform.  
Instead, it is designed as:

- A modular monolith using Spring Boot
- A lightweight Go event-processing service
- A realistic portfolio project for backend/system engineering

---

# Goals

## Primary Goals

- Build a strong portfolio-level backend project
- Learn practical system design concepts
- Learn inter-service communication
- Improve Spring Boot architecture skills
- Learn Go through practical usage
- Understand asynchronous workflows

---

# Tech Stack

## Frontend

- Next.js
- TypeScript
- Tailwind CSS

## Main Backend

- Spring Boot
- Spring Security
- Spring Data JPA
- JWT Authentication

## Event Service

- Go
- Gin

## Database

- MySQL

## Future Optional Additions

- Docker
- Redis
- RabbitMQ
- WebSockets

---

# System Architecture

```text
Next.js Frontend
        ↓
Spring Boot Main API
        ↓
MySQL Database

Spring Boot
        ↓ HTTP
Go Gin Event Service
```

---

# Core Concept

The Spring Boot application handles:

- Business logic
- Authentication
- Order management
- Inventory
- User management
- Transactions

The Go service handles:

- Timers
- Delayed jobs
- Async processing
- Order expiration
- Background tasks

---

# Main Features

# 1. Authentication System

## Features

- User registration
- User login
- JWT authentication
- Role-based access control

## Roles

- ADMIN
- STAFF

---

# 2. Order Management

## Features

- Create order
- Update order status
- Cancel order
- View order history
- Track order timeline

## Order States

```text
PENDING
PAID
PROCESSING
COMPLETED
CANCELLED
EXPIRED
```

---

# 3. Inventory Management

## Features

- Add products
- Update stock
- Track inventory
- Deduct stock during order creation

---

# 4. Event Processing System

Handled by the Go service.

## Features

- Payment timeout handling
- Automatic order expiration
- Delayed background jobs
- Async workflows

---

# Example Workflow

## Order Timeout Flow

```text
1. User creates order
2. Spring Boot saves order
3. Spring Boot sends request to Go service
4. Go service starts timer
5. Timer expires
6. Go service calls Spring Boot callback API
7. Spring Boot marks order as EXPIRED
```

---

# Project Structure

# Frontend Structure

```text
/app
/components
/lib
/hooks
/services
/types
```

---

# Spring Boot Structure

```text
src/main/java/com/project

/auth
/orders
/inventory
/users
/common
/config
/security
```

---

# Go Service Structure

```text
/cmd/api
/internal/handlers
/internal/services
/internal/jobs
/internal/models
```

---

# Database Design

# Users Table

| Column   | Type    |
| -------- | ------- |
| id       | bigint  |
| name     | varchar |
| email    | varchar |
| password | varchar |
| role     | varchar |

---

# Products Table

| Column | Type    |
| ------ | ------- |
| id     | bigint  |
| name   | varchar |
| stock  | int     |
| price  | decimal |

---

# Orders Table

| Column        | Type     |
| ------------- | -------- |
| id            | bigint   |
| customer_name | varchar  |
| status        | varchar  |
| total         | decimal  |
| created_at    | datetime |
| expires_at    | datetime |

---

# Order Items Table

| Column     | Type    |
| ---------- | ------- |
| id         | bigint  |
| order_id   | bigint  |
| product_id | bigint  |
| quantity   | int     |
| price      | decimal |

---

# API Design

# Authentication APIs

## POST /auth/register

Create user account.

## POST /auth/login

Authenticate user and return JWT token.

---

# Order APIs

## POST /orders

Create order.

## GET /orders

Get all orders.

## GET /orders/{id}

Get order details.

## PATCH /orders/{id}/status

Update order status.

## POST /orders/{id}/expire

Expire order.

---

# Product APIs

## POST /products

Create product.

## GET /products

Get all products.

## PATCH /products/{id}

Update product.

---

# Go Service APIs

## POST /schedule-timeout

Example Request:

```json
{
  "orderId": 1,
  "timeoutSeconds": 900
}
```

---

# Security

## Authentication

- JWT-based authentication

## Authorization

- Role-based access control

## Passwords

- BCrypt hashing

---

# Future Enhancements

## Optional Features

- Email notifications
- Dashboard analytics
- Audit logging
- Retry mechanism
- WebSockets
- Redis caching
- RabbitMQ
- Dockerization

---

# Learning Goals

# Spring Boot

- Modular architecture
- JPA relationships
- Security
- Transactions
- REST API design

# Go

- Gin framework
- Goroutines
- Timers
- Background workers
- Service communication

# Systems Design

- Async workflows
- Service separation
- Event-driven concepts
- State management

---

# Development Phases

# Phase 1 — Core Backend

- Authentication
- Products
- Orders
- Inventory
- Database schema

---

# Phase 2 — Frontend

- Dashboard
- Order pages
- Product pages
- Login system

---

# Phase 3 — Go Event Service

- Timeout scheduler
- Expiration handling
- Callback APIs

---

# Phase 4 — Integration

- Connect services
- Refactor architecture
- Improve error handling

---

# Phase 5 — Deployment

- Docker basics
- docker-compose
- Local deployment

---

# Non-Goals

The project will NOT initially include:

- Kubernetes
- Full microservices architecture
- Kafka
- Event sourcing
- CQRS
- Distributed databases
- Advanced cloud infrastructure

---

# Portfolio Value

This project demonstrates:

- Backend engineering
- Systems thinking
- Event-driven workflows
- Service communication
- Real-world architecture concepts
- Full-stack integration
- Practical software engineering skills
