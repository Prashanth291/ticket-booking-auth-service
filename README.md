# Auth Service

**Identity and Access Management for the Anti-Crash IPL Ticket Flash Sale Engine**

[![Java](https://img.shields.io/badge/Java-21-orange)]()
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3-brightgreen)]()
[![PostgreSQL](https://img.shields.io/badge/Database-PostgreSQL-blue)]()

---

## Table of Contents

- [Overview](#overview)
- [Features](#features)
- [Architecture](#architecture)
- [Tech Stack](#tech-stack)
- [Project Structure](#project-structure)
- [Getting Started](#getting-started)
- [API Reference](#api-reference)
- [JWT Claims](#jwt-claims)
- [Roles and Authorization](#roles-and-authorization)
- [Security](#security)
- [Database Schema](#database-schema)
- [Roadmap](#roadmap)
- [Ecosystem](#ecosystem)
- [Contributors](#contributors)

---

## Overview

The **Auth Service** is the central identity provider for the IPL Ticket Booking Platform. It handles user authentication, authorization, JWT token issuance, OAuth2 login, and role-based access control for the entire system.

During high-demand IPL ticket flash sales, millions of users may attempt to access the platform within the same narrow time window. This service is designed to authenticate and authorize that traffic securely and reliably, acting as the gatekeeper for the Booking, Queue, Payment, and Event Management services.

As the foundation of the platform, the Auth Service is built to be stateless, horizontally scalable, and easy to integrate with the rest of the microservices ecosystem via service discovery.

---

## Features

- User registration and login
- JWT-based stateless authentication
- Role-Based Access Control (RBAC)
- OAuth2 login via Google and GitHub
- Secure password hashing with BCrypt
- PostgreSQL-backed persistence
- Spring Security integration
- RESTful authentication APIs
- Service discovery support via Eureka

---

## Architecture

```text
Client
   │
   ▼
Auth Controller
   │
   ▼
Auth Service
   │
   ├── User Repository
   ├── Password Encoder
   ├── JWT Service
   └── OAuth2 Integration
   │
   ▼
PostgreSQL
```

The Auth Controller exposes REST endpoints, which delegate to the Auth Service layer. This layer coordinates user persistence, password encoding, JWT generation/validation, and OAuth2 provider integration, with PostgreSQL as the system of record.

---

## Tech Stack

| Category           | Technology                  |
|--------------------|------------------------------|
| Language           | Java 21                     |
| Framework          | Spring Boot 3                |
| Security           | Spring Security              |
| Authentication     | JWT                          |
| OAuth Providers    | Google, GitHub                |
| Database           | PostgreSQL                    |
| ORM                | Spring Data JPA, Hibernate    |
| Build Tool         | Maven                         |
| Service Discovery  | Eureka                         |
| Testing            | Postman                       |

---

## Project Structure

```text
src/main/java/com/ipl_ticket_booking/auth_service
├── config           # Security, JWT, and OAuth2 configuration
├── controller        # REST API endpoints
├── dto               # Request/response data transfer objects
├── entity            # JPA entities (User, etc.)
├── repository         # Spring Data JPA repositories
├── security          # Authentication/authorization filters and providers
├── service            # Business logic for auth, JWT, and OAuth2
└── AuthServiceApplication.java
```

---

## Getting Started

### Prerequisites

- Java 21+
- Maven 3.8+
- PostgreSQL 14+
- Eureka Server (for service discovery, optional in standalone mode)

### Installation

```bash
# Clone the repository
git clone <repository-url>
cd auth-service

# Configure your database and OAuth2 credentials in application.yml

# Build the project
mvn clean install

# Run the service
mvn spring-boot:run
```

The service will start on its configured port and register with Eureka if discovery is enabled.

---

## API Reference

### Register User

Creates a new local user account.

```http
POST /api/v1/auth/register
Content-Type: application/json
```

**Request Body**

```json
{
  "username": "prasanth",
  "email": "prasanth@gmail.com",
  "password": "password123"
}
```

---

### Login User

Authenticates a user and returns a JWT.

```http
POST /api/v1/auth/login
Content-Type: application/json
```

**Request Body**

```json
{
  "usernameOrEmail": "prasanth",
  "password": "password123"
}
```

---

## JWT Claims

Each issued token includes the following claims:

```json
{
  "userId": "uuid",
  "role": "USER",
  "sub": "user@example.com"
}
```

---

## Roles and Authorization

The service supports the following roles:

```text
USER
ADMIN
```

Authorization is enforced at the endpoint level using Spring Security, with access decisions driven by the `role` claim embedded in each JWT.

---

## Security

- **BCrypt** password hashing for all locally stored credentials
- **JWT-based authentication** with a stateless security architecture (no server-side session state)
- **OAuth2 support** for federated login via Google and GitHub
- **Protected API endpoints**, gated by authentication and role checks
- **Role-Based Access Control (RBAC)** enforced through Spring Security

---

## Database Schema

### User Entity

| Field        | Description                          |
|--------------|----------------------------------------|
| `id`         | Unique identifier (UUID)                |
| `username`   | User's chosen username                  |
| `email`      | User's email address                     |
| `password`   | BCrypt-hashed password (null for OAuth2 users) |
| `role`       | Assigned role (`USER` / `ADMIN`)          |
| `provider`   | Authentication provider                   |
| `providerId` | Identifier from the external provider, if applicable |
| `createdAt`  | Record creation timestamp                  |
| `updatedAt`  | Record last-updated timestamp              |

**Supported Providers**

```text
LOCAL
GOOGLE
GITHUB
```

---

## Roadmap

Planned enhancements for future releases:

- [ ] Refresh tokens
- [ ] Email verification
- [ ] Password reset flow
- [ ] Multi-Factor Authentication (MFA)
- [ ] Redis-based token blacklisting
- [ ] Audit logging
- [ ] API rate limiting

---

## Ecosystem

The Auth Service is one component of a larger distributed system designed to handle IPL flash-sale traffic at scale:

| Service               | Status      |
|-----------------------|-------------|
| Auth Service          | ✅ Complete |
| Event Service         | Planned     |
| Inventory Service     | Planned     |
| Queue Service         | Planned     |
| Booking Service       | Planned     |
| Payment Service       | Planned     |
| Notification Service  | Planned     |

Together, these services power a highly scalable IPL ticket booking platform built to absorb flash-sale traffic spikes while preventing overselling and maintaining a seamless user experience.

---

## Contributors

Built as part of the **Anti-Crash IPL Ticket Flash Sale Engine** project.

- **Prasanth Kumar Bollinedi**
- **Kella Lakshmi Sri Harsha**

