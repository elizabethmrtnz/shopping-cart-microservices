# 🛒 Shopping Cart Microservices

This project implements a microservices-based shopping cart system using Spring Boot, following best practices, SOLID principles, and clean architecture.

---

## Architecture

The system is composed of the following microservices:

- **product-service**
    - Acts as a proxy to external API (FakeStore API)
- **order-service**
    - Handles order creation, calculation, and lifecycle
- **payment-service**
    - Simulates payment processing

---

## Tech Stack

- Java 21
- Spring Boot 3
- Spring Web
- Spring Data JPA
- OpenFeign
- Lombok
- H2 Database
- Maven (multi-module)

---

## Design Principles

- SOLID principles applied
- Clean separation of concerns
- Microservices decoupled architecture
- DTO isolation between services
- Adapter pattern for external integrations

---

## Business Flow

1. Retrieve products from external API
2. Create order with selected products
3. Calculate total dynamically
4. Process payment
5. Update order status

---

## Order Status Flow

API Endpoints

1. Products
GET /api/products/all
GET /api/products/{id}

2. Orders
POST /api/orders
GET /api/orders/{id}
POST /api/orders/{id}/pay
POST /api/orders/{id}/cancel

3. Payments
POST /api/payments
