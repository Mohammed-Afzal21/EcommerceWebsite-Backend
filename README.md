# E-Commerce Backend Application

A backend application developed using **Java and Spring Boot** to manage e-commerce product operations through RESTful APIs. The application follows a layered architecture and integrates PostgreSQL for data persistence, Spring Security with JWT authentication, Swagger/OpenAPI for API documentation, and Docker for containerization.

## Table of Contents

- [Project Overview](#project-overview)
- [Features](#features)
- [Technology Stack](#technology-stack)
- [Application Architecture](#application-architecture)
- [Project Structure](#project-structure)
- [Database and Persistence](#database-and-persistence)
- [Authentication and Security](#authentication-and-security)
- [API Documentation](#api-documentation)
- [Exception Handling and Validation](#exception-handling-and-validation)
- [Testing](#testing)
- [Docker and Containerization](#docker-and-containerization)
- [Prerequisites](#prerequisites)
- [Environment Configuration](#environment-configuration)
- [Run Locally](#run-locally)
- [Run Using Docker Compose](#run-using-docker-compose)
- [API Testing](#api-testing)
- [Future Improvements](#future-improvements)
- [Author](#author)

---

## Project Overview

The E-Commerce Backend Application provides REST APIs for managing products and related backend operations.

The application uses Spring Boot to develop the backend, PostgreSQL to store application data, and Spring Data JPA with Hibernate for database interaction.

It follows a layered architecture that separates request handling, business logic, database operations, entity models, DTOs, and exception handling.

Spring Security and JWT are used to secure application endpoints, while Swagger UI provides interactive API documentation.

The application can also be containerized using Docker and Docker Compose.

## Features

### 1. Product Management

- Create new products.
- Retrieve product information.
- Retrieve all products.
- Search products.
- Filter products based on price.
- Retrieve available products.
- Delete products.
- Manage product stock.

### 2. Database Integration

- PostgreSQL database integration.
- Spring Data JPA for database operations.
- Hibernate ORM for object-relational mapping.
- Entity relationships.
- Custom database queries.
- Pagination for retrieving product records.

### 3. Authentication and Security

- Spring Security configuration.
- JWT-based authentication.
- BCrypt password hashing.
- Stateless security configuration.
- Secured application endpoints.
- Authentication and authorization handling.

### 4. Validation and Exception Handling

- Request data validation.
- Centralized global exception handling.
- Custom resource-not-found exception.
- Structured error responses.

### 5. API Documentation

- Swagger UI integration.
- OpenAPI-based REST API documentation.
- Interactive API endpoint exploration and testing.

### 6. Unit Testing

- JUnit 5.
- Mockito.
- Service-layer unit testing.
- Mocking dependencies during tests.

### 7. Docker

- Custom Dockerfile.
- Docker image creation.
- Docker Compose configuration.
- PostgreSQL container integration.
- Environment-based configuration.

---

## Technology Stack

| Category | Technologies |
|---|---|
| Programming Language | Java |
| Backend Framework | Spring Boot |
| Web Framework | Spring MVC |
| Security | Spring Security |
| Authentication | JWT |
| Password Hashing | BCrypt |
| ORM | Hibernate |
| Data Access | Spring Data JPA |
| Database | PostgreSQL |
| API Architecture | REST APIs |
| API Documentation | Swagger UI, OpenAPI |
| Testing | JUnit 5, Mockito |
| Build Tool | Maven |
| API Testing | Postman |
| Containerization | Docker, Docker Compose |
| IDE | IntelliJ IDEA |

---

## Application Architecture

The application follows a layered architecture.

```text
Client
  |
  v
REST API / Controller Layer
  |
  v
Service Layer
  |
  v
Repository Layer
  |
  v
Spring Data JPA / Hibernate
  |
  v
PostgreSQL Database
```

### Architecture Components

**1. Controller Layer**

- Handles incoming HTTP requests.
- Exposes REST API endpoints.
- Accepts request data.
- Returns API responses.

**2. Service Layer**

- Contains application business logic.
- Processes product-related operations.
- Coordinates operations between controllers and repositories.

**3. Repository Layer**

- Handles database communication.
- Uses Spring Data JPA.
- Performs database queries and persistence operations.

**4. Entity Layer**

- Defines application data models.
- Maps Java objects to database tables using JPA annotations.

**5. DTO Layer**

- Handles request and response data transfer.
- Separates API data structures from database entities.

**6. Exception Layer**

- Contains custom exceptions.
- Handles application errors centrally.
- Provides structured error responses.

**7. Configuration Layer**

- Contains application configuration.
- Defines Spring Security settings.
- Configures authentication and security-related components.

---

## Project Structure

```text
ecommerce/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/afzal/ecommerce/
│   │   │       │
│   │   │       ├── EcommerceApplication.java
│   │   │       │
│   │   │       ├── config/
│   │   │       │
│   │   │       ├── controller/
│   │   │       │
│   │   │       ├── services/
│   │   │       │
│   │   │       ├── repository/
│   │   │       │
│   │   │       ├── entity/
│   │   │       │
│   │   │       ├── dto/
│   │   │       │
│   │   │       └── exception/
│   │   │
│   │   └── resources/
│   │       └── application.properties
│   │
│   └── test/
│       └── java/
│
├── Dockerfile
├── docker-compose.yml
├── .dockerignore
├── .gitignore
├── pom.xml
└── README.md
```

---

## Database and Persistence

The application uses PostgreSQL as its relational database.

Spring Data JPA and Hibernate are used to manage database interactions.

### Database Features

- Entity-to-table mapping.
- Database relationships.
- CRUD operations.
- Custom repository queries.
- Pagination.
- Product stock operations.

### Database Configuration

The application uses environment variables for database configuration.

Example:

```properties
spring.datasource.url=${DB_URL:jdbc:postgresql://localhost:5432/ecommerce}
spring.datasource.username=${DB_USERNAME:postgres}
spring.datasource.password=${DB_PASSWORD}

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
spring.jpa.open-in-view=false
```

**Note:** Actual credentials are supplied through environment variables and are not stored in the public repository.

---

## Authentication and Security

Spring Security is used to secure application endpoints.

JWT is used for token-based authentication.

### Security Components

- Spring Security configuration.
- JWT token generation and validation.
- JWT authentication filter.
- BCrypt password hashing.
- Stateless session management.
- Authentication and authorization rules.

### Authentication Flow

```text
Client
  |
  v
Authentication Request
  |
  v
Spring Security
  |
  v
Credential Verification
  |
  v
JWT Generation
  |
  v
Client Receives Token
  |
  v
Subsequent API Request
  |
  v
JWT Authentication Filter
  |
  v
Token Validation
  |
  v
Authorized API Access
```

The authentication endpoints are configured under `/api/auth/**`.

---

## API Documentation

The application integrates **Swagger UI and OpenAPI** for REST API documentation.

Swagger provides an interactive interface to explore available endpoints, understand request and response structures, and test APIs.

### Access Swagger UI

After starting the application, open:

```text
http://localhost:8080/swagger-ui/index.html
```

OpenAPI specification:

```text
http://localhost:8080/v3/api-docs
```

---

## Exception Handling and Validation

The application includes centralized exception handling to manage errors consistently.

### Implemented Features

- Request validation.
- Custom ResourceNotFoundException.
- Global exception handling.
- Structured error responses.
- Handling invalid and missing resources.

This helps improve API reliability and maintainability.

---

## Testing

The project uses JUnit 5 and Mockito for unit testing.

### Testing Technologies

- JUnit 5: Unit testing framework.
- Mockito: Mocking dependencies.
- Spring Boot Test: Spring application testing support.

### Testing Scope

- Service-layer unit tests.
- Mocking repository dependencies.
- Testing business logic.
- Verifying service responses and exception scenarios.

Run tests using Maven:

```bash
mvn test
```

---

## Docker and Containerization

Docker is used to containerize the Spring Boot application.

Docker Compose is used to manage the application and PostgreSQL database containers.

### Docker Components

**Dockerfile**

- Uses an Eclipse Temurin Java runtime image.
- Sets the application working directory.
- Copies the packaged Spring Boot JAR.
- Exposes application port 8080.
- Starts the application using the Java command.

**Docker Compose**

- Defines the Spring Boot application service.
- Defines the PostgreSQL database service.
- Configures environment variables.
- Maps application and database ports.
- Uses a named volume for PostgreSQL data persistence.

### Docker Commands

Build the application:

```bash
mvn clean package
```

Build and start containers:

```bash
docker compose up --build -d
```

Check running containers:

```bash
docker compose ps
```

View application logs:

```bash
docker compose logs -f app
```

Stop containers:

```bash
docker compose down
```

Stop containers without deleting the database volume:

```bash
docker compose down
```

---

## Prerequisites

Install the following tools before running the application:

- Java Development Kit (JDK 24).
- Maven.
- PostgreSQL, if running without Docker.
- Docker Desktop, if using Docker Compose.
- Git.
- IntelliJ IDEA or another Java IDE.

---

## Environment Configuration

Create a local `.env` file in the project root for Docker Compose.

Example:

```env
DB_PASSWORD=your_database_password
APP_JWT_SECRET=your_generated_jwt_secret
```

For local execution, configure the required environment variables in your operating system or IDE run configuration.

Required variables:

| Variable | Purpose |
|---|---|
| DB_URL | PostgreSQL JDBC connection URL |
| DB_USERNAME | PostgreSQL username |
| DB_PASSWORD | PostgreSQL password |
| APP_JWT_SECRET | JWT signing secret |

**Security:** Never commit `.env`, real database passwords, JWT secrets, or other credentials to GitHub.

---

## Run Locally

### Step 1: Clone the repository

```bash
git clone https://github.com/Mohammed-Afzal21/ecommerce-backend-springboot.git
```

### Step 2: Navigate to the project

```bash
cd ecommerce-backend-springboot
```

### Step 3: Configure PostgreSQL

Create a PostgreSQL database named:

```sql
CREATE DATABASE ecommerce;
```

Configure the required environment variables.

### Step 4: Build the application

```bash
mvn clean install
```

### Step 5: Run the application

```bash
mvn spring-boot:run
```

The application runs on:

```text
http://localhost:8080
```

---

## Run Using Docker Compose

Make sure Docker Desktop is running.

Configure the local `.env` file with your own credentials.

Build and start the application:

```bash
docker compose up --build -d
```

Check the containers:

```bash
docker compose ps
```

Access the application:

```text
http://localhost:8080
```

Access Swagger UI:

```text
http://localhost:8080/swagger-ui/index.html
```

---

## API Testing

REST APIs can be tested using:

- Swagger UI.
- Postman.

Swagger UI provides interactive API documentation, while Postman can be used to send HTTP requests and inspect API responses.

Refer to the available controller endpoints and Swagger documentation for the exact API routes and request formats.

---

## Future Improvements

Potential future enhancements include:

- Shopping cart management.
- Order processing.
- Payment gateway integration.
- Product image management.
- Advanced inventory management.
- Deployment to a cloud platform.

These are possible future enhancements and are not part of the current implementation.

---

## Author

**Mohammed Afzal**

- GitHub: https://github.com/Mohammed-Afzal21
- LinkedIn: https://linkedin.com/in/mohammed-afzal-a85872249
- Email: mohammedafzalk07@gmail.com

---

If you find this project useful, consider giving the repository a star.
