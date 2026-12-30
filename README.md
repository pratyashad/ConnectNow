# ConnectNow 🚀

**A Microservices-Based Job Portal built using Java and Spring Boot**

ConnectNow is a job portal application designed to connect candidates with recruiters. The project follows a microservices architecture, with separate services for authentication, user management, service discovery, and API routing.

The application supports three primary roles:

- **CANDIDATE** – Browse job opportunities and apply for jobs.
- **RECRUITER** – Manage job postings and find potential candidates.
- **ADMIN** – Manage and administer the platform.

The project is being developed incrementally, with a focus on understanding microservices architecture, REST APIs, authentication, service discovery, and inter-service communication.

## 🛠️ Tech Stack

| Category | Technologies |
|---|---|
| Language | Java |
| Backend Framework | Spring Boot |
| Security | Spring Security, JWT |
| ORM | Spring Data JPA, Hibernate |
| Database | PostgreSQL |
| Service Discovery | Netflix Eureka |
| API Gateway | Spring Cloud Gateway |
| Password Encryption | BCrypt |
| Build Tool | Maven |
| Containerization | Docker (PostgreSQL) |
| API Testing | Postman |
| IDE | IntelliJ IDEA |

## 🏗️ Architecture

ConnectNow follows a microservices-based architecture.

### Current Services

| Service | Responsibility | Port |
|---|---|---:|
| Discovery Server | Service registration and discovery using Eureka | 8761 |
| API Gateway | Central entry point and request routing | 8080 |
| Auth Service | User registration, login, JWT generation and authentication | 8082 |
| User Service | User profile management and CRUD operations | 8081 |
| Job Service | Job-related functionality – currently under development | In progress |

### Architecture Overview

```text
                    Client / Postman
                           |
                           v
                     API Gateway
                       :8080
                           |
              +------------+------------+
              |                         |
              v                         v
          Auth Service              User Service
            :8082                     :8081
              |                         |
              v                         v
        connectnow_auth          connectnow_users
              \                         /
               \                       /
                +---------------------+
                          |
                    PostgreSQL
                 (Docker Container)

                  Discovery Server
                       :8761
                    (Eureka)
```

The API Gateway uses Eureka service discovery and load balancing to route requests to registered services.

## ✨ Implemented Features

### 1. Authentication and Authorization

- User registration and login.
- Password hashing using BCrypt.
- JWT-based authentication.
- Stateless authentication using Spring Security.
- Role-based authorization for ADMIN, RECRUITER and CANDIDATE.
- Custom exception handling for authentication and authorization failures.
- HTTP 401 Unauthorized and 403 Forbidden responses.

### 2. User Management

- Register user profiles.
- Retrieve a user by ID.
- Retrieve all users.
- Update user profile details.
- Delete user profiles.
- Request validation using Jakarta Bean Validation.
- Duplicate username and email checks.
- Global exception handling.

### 3. API Gateway

- Centralized entry point for client requests.
- Routes requests to Auth Service and User Service.
- Service discovery through Eureka.
- JWT signature and expiration validation.
- Protected API routes using Bearer tokens.

### 4. Service Discovery

- Eureka Server setup.
- Microservice registration and discovery.
- Dynamic service lookup through service names.

## 🔐 API Endpoints

The following endpoints are currently available through the API Gateway.

**Base URL:** `http://localhost:8080`

### Authentication APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/auth/register` | Register an account |
| POST | `/api/auth/login` | Authenticate and receive JWT |

### User Management APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/users` | Create a user profile |
| GET | `/api/users` | Retrieve all users |
| GET | `/api/users/{id}` | Retrieve a user by ID |
| PUT | `/api/users/{id}` | Update user details |
| DELETE | `/api/users/{id}` | Delete a user |

Protected endpoints require a valid JWT in the request header:

```http
Authorization: Bearer <access_token>
```

Role-based permissions are enforced by the downstream services.

## 🗄️ Database

PostgreSQL is used for persistence, with separate databases for authentication and user profile management.

| Database | Responsibility |
|---|---|
| `connectnow_auth` | Authentication and credentials |
| `connectnow_users` | User profile information |

PostgreSQL currently runs inside a Docker container using Docker Desktop.

The Spring Boot microservices are run locally through IntelliJ IDEA.

## 🚀 Running the Project Locally

### Prerequisites

- Java
- Maven
- Docker Desktop
- IntelliJ IDEA
- Postman

### Setup

1. Clone the repository:

   ```bash
   git clone https://github.com/pratyashad/ConnectNow.git
   ```

2. Open the project in IntelliJ IDEA.

3. Start Docker Desktop and ensure the PostgreSQL container is running on port `5432`.

4. Configure the local application YAML files for each service with the required database credentials, JWT secret, and service configuration.

   **Note:** Local YAML configuration files containing credentials are intentionally excluded from Git.

5. Start the services in the following order:

   - Discovery Server
   - User Service
   - Auth Service
   - API Gateway

6. Verify the Eureka dashboard:

   ```text
   http://localhost:8761
   ```

7. Use Postman to test the APIs through:

   ```text
   http://localhost:8080
   ```

## 📌 Project Status

**Implemented:**
- Eureka Discovery Server
- Authentication Service with JWT and Spring Security
- User Service with CRUD operations and role-based authorization
- API Gateway with service routing and JWT validation
- PostgreSQL database integration

**Currently in progress:**
- Job Service implementation and job management APIs.

**Planned enhancements:**
- Application Service for candidate job applications.
- Apache Kafka for event-driven communication.
- Notification Service.
- OpenFeign for synchronous inter-service communication.
- Resilience4j for fault tolerance.
- Dockerization of individual microservices.
- AI-powered job matching.

## 🎯 Project Goal

The goal of ConnectNow is to build a scalable job portal while gaining practical experience with Java backend development, Spring Boot, microservices architecture, distributed systems, authentication, and asynchronous communication.

This is an evolving project, and its architecture and features will continue to grow as development progresses.
