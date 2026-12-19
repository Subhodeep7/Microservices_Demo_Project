# Microservices Architecture

A Spring Boot-based microservices project demonstrating service discovery, inter-service communication, centralized service monitoring, and distributed tracing.

## Project Overview

This project explores the implementation of a microservices architecture using Spring Boot and Spring Cloud. It consists of independently developed services that communicate with each other through service discovery and declarative REST clients.

The architecture uses Netflix Eureka for service registration and discovery, OpenFeign for inter-service communication, Spring Boot Admin for service monitoring, and Zipkin for distributed tracing.

## Architecture

The project consists of the following components:

| Service | Responsibility |
|---|---|
| Admin-Registry | Centralized monitoring of Spring Boot applications |
| Service-Registry | Service registration and discovery using Netflix Eureka |
| Greet_API | Greeting-related REST API service |
| Welcome_API | Welcome-related REST API service |

## Technologies Used

- **Java 21** – Core programming language
- **Spring Boot** – Application development framework
- **Spring Cloud** – Microservices infrastructure
- **Spring Cloud Netflix Eureka** – Service discovery and registration
- **Spring Cloud OpenFeign** – Declarative REST client for inter-service communication
- **Spring Boot Admin** – Application monitoring and management
- **Zipkin** – Distributed tracing
- **Maven** – Dependency management and build automation
- **REST APIs** – Communication between services

## Project Structure

```text
Microservices/
│
├── Admin-Registry/
│   ├── src/
│   └── pom.xml
│
├── Service-Registry/
│   ├── src/
│   └── pom.xml
│
├── Greet_API/
│   ├── src/
│   └── pom.xml
│
├── Welcome_API/
│   ├── src/
│   └── pom.xml
│
├── .gitignore
└── README.md
```

## Microservices Components

### 1. Service Registry

Uses Netflix Eureka Server to provide service registration and discovery.

- Maintains a registry of available microservices.
- Allows services to register themselves.
- Enables service discovery without hardcoding service locations.

### 2. Admin Registry

Uses Spring Boot Admin to monitor registered Spring Boot applications.

- Provides application monitoring.
- Displays application health and status.
- Helps observe registered services.

### 3. Greet API

A Spring Boot REST API responsible for greeting-related operations.

It acts as one of the independently deployable services within the architecture.

### 4. Welcome API

A Spring Boot REST API responsible for welcome-related operations.

It uses OpenFeign to communicate with other microservices through service discovery.

## Communication Flow

The intended service communication architecture is:

```text
                 Client
                   |
                   v
              Welcome API
                   |
                   | OpenFeign
                   v
                Greet API

                   |
          Service Discovery
                   |
                   v
             Eureka Server

          Monitoring:
          Spring Boot Admin

          Distributed Tracing:
                 Zipkin
```

## Getting Started

### Prerequisites

Make sure the following are installed:

- JDK 21 or later
- Maven
- IntelliJ IDEA or another Java IDE
- Git

### Running the Project

Start the services in the following order:

1. **Service Registry** – Start the Eureka Server.
2. **Admin Registry** – Start the Spring Boot Admin Server.
3. **Greet API** – Start the greeting service.
4. **Welcome API** – Start the welcome service.

Ensure the service names and ports are configured correctly in their respective `application.properties` files.

### Running Zipkin

Zipkin can be started separately using Docker:

```bash
docker run -d -p 9411:9411 \
  --name zipkin \
  openzipkin/zipkin
```

Access the Zipkin dashboard at:

```text
http://localhost:9411
```

## Key Concepts Demonstrated

- Microservices architecture
- Service registration and discovery
- Inter-service REST communication
- Declarative REST clients using OpenFeign
- Centralized application monitoring
- Distributed tracing
- Independent Spring Boot applications

## Learning Objectives

This project is intended to develop practical understanding of building and managing distributed applications using the Spring Boot and Spring Cloud ecosystem.

## Author

**Subhodeep Mitra**

B.Tech – Computer Science and Engineering (Artificial Intelligence & Machine Learning)

---

*Developed as a hands-on learning project to understand Spring Boot and Microservices architecture.*