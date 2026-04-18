# ProjectA - Flight Data Processing Application

A Spring Boot-based microservice application designed for real-time flight data processing, management, and tracking. The application integrates multiple technologies including Apache Kafka, PostgreSQL, MongoDB, and WebSocket support for live data streaming.

## 📋 Table of Contents

- [Project Overview](#project-overview)
- [Features](#features)
- [Technology Stack](#technology-stack)
- [Prerequisites](#prerequisites)
- [Installation & Setup](#installation--setup)
- [Running the Application](#running-the-application)
- [Architecture](#architecture)
- [API Endpoints](#api-endpoints)
- [Configuration](#configuration)
- [Database Setup](#database-setup)
- [Kafka Configuration](#kafka-configuration)
- [Testing](#testing)
- [Project Structure](#project-structure)
- [Contributing](#contributing)

## 🎯 Project Overview

ProjectA is a flight data processing microservice built with Spring Boot 3.5.3 and Java 17. It provides capabilities to:
- Consume real-time flight data from Apache Kafka topics
- Store and retrieve flight information from multiple databases
- Stream live geo-location data via WebSocket
- Track aircraft and flight operations
- Provide RESTful APIs for flight data management

## ✨ Features

- **Real-time Data Processing**: Kafka consumer for processing incoming flight data streams
- **Multi-Database Support**: 
  - PostgreSQL for relational data
  - MongoDB for document-based data
- **WebSocket Support**: Real-time data streaming to connected clients
- **RESTful API**: Comprehensive REST endpoints for flight management
- **Security**: Spring Security integration with basic authentication
- **API Documentation**: Swagger/OpenAPI integration for API documentation
- **Logging & Monitoring**: AOP-based logging, Spring Actuator for health checks
- **Data Validation**: Input validation using Jakarta validation
- **Exception Handling**: Global exception handling with custom exceptions
- **Object Mapping**: MapStruct for efficient DTO transformations

## 🛠 Technology Stack

- **Framework**: Spring Boot 3.5.3
- **Language**: Java 17
- **Build Tool**: Maven
- **Message Broker**: Apache Kafka 3.2.0
- **Databases**: 
  - PostgreSQL 42.7.8
  - MongoDB 3.5.6
- **ORM**: Spring Data JPA with Hibernate
- **Utilities**: Lombok, MapStruct
- **API Documentation**: Springdoc OpenAPI 2.8.9
- **Testing**: JUnit, Spring Boot Test

## 📋 Prerequisites

Before running the application, ensure you have the following installed:

- **Java 17** or higher
- **Maven 3.6.0** or higher
- **Apache Kafka** (running on localhost:9092)
- **PostgreSQL** (running on localhost:5433)
- **MongoDB** (running on localhost:27017)

## 🚀 Installation & Setup

### 1. Clone the Repository

```bash
git clone <repository-url>
cd ProjectA
```

### 2. Build the Project

```bash
mvn clean install
```

This will compile the source code, run tests, and create the JAR file in the `target/` directory.

### 3. Optional: Build Docker Image

```bash
mvn spring-boot:build-image
```

Or use the provided Dockerfile:

```bash
docker build -t projecta:latest .
```

## ▶️ Running the Application

### Option 1: Using Maven

```bash
mvn spring-boot:run
```

### Option 2: Using JAR File

```bash
java -jar target/ProjectA-0.0.1-SNAPSHOT.jar
```

### Option 3: Using Docker

```bash
docker run -p 8081:8081 projecta:latest
```

The application will start on `http://localhost:8081`

## 🏗️ Architecture

### Layered Architecture

```
Controller Layer
    ↓
Service Layer (Business Logic)
    ↓
Repository Layer (Data Access)
    ↓
Database Layer (PostgreSQL, MongoDB)
```

### Key Components

- **Controllers**: Handle HTTP requests and route to services
- **Services**: Implement business logic and orchestrate operations
- **Repositories**: Interact with databases (JPA for PostgreSQL, Spring Data MongoDB for MongoDB)
- **Consumers**: Kafka consumers for processing real-time data
- **WebSocket**: Configuration for real-time data streaming
- **Transformers**: Business-to-VO transformations using MapStruct
- **Exception Handlers**: Global exception handling and custom exceptions
- **Aspects**: AOP-based cross-cutting concerns (logging, etc.)

## 📡 API Endpoints

### Flight Management

- **Create Flight**
  - Method: `POST`
  - Endpoint: `/flight`
  - Request Body:
    ```json
    {
      "flightNumber": "AA123",
      "aircraft": {},
      ...
    }
    ```
  - Response: `202 Accepted`

### Swagger UI

Access the API documentation at:
```
http://localhost:8081/swagger-ui.html
```

## ⚙️ Configuration

### Application Properties (`application.properties`)

The application uses the following key configurations:

```properties
# Server Configuration
spring.application.name=ProjectA
server.port=8081
spring.profiles.active=dev

# Kafka Configuration
spring.kafka.bootstrap-servers=localhost:9092
spring.kafka.consumer.group-id=flight-data-group
spring.kafka.listener.concurrency=2

# PostgreSQL Configuration
spring.datasource.url=jdbc:postgresql://localhost:5433/flightradar
spring.datasource.username=postgres
spring.datasource.password=123456
spring.jpa.hibernate.ddl-auto=update

# MongoDB Configuration
spring.data.mongodb.uri=mongodb://localhost:27017/flightradar

# Security Configuration
spring.security.user.name=admin
spring.security.user.password=pass

# Actuator Configuration
management.endpoints.web.exposure.include=*
```

## 🗄️ Database Setup

### PostgreSQL

1. Create the database:
```sql
CREATE DATABASE flightradar;
```

2. Update connection details in `application.properties` if using different credentials.

3. Tables will be created automatically via Hibernate (based on `spring.jpa.hibernate.ddl-auto=update`).

### MongoDB

1. Ensure MongoDB is running on localhost:27017

2. Collections will be created automatically when data is inserted.

## 🔌 Kafka Configuration

### Topics

The application consumes from the following Kafka topic(s):
- **Topic**: `flight-data-topic` (configurable)
- **Consumer Group**: `flight-data-group`
- **Message Format**: JSON

### Setting up Kafka

1. Start Zookeeper:
```bash
zkServer.sh start
```

2. Start Kafka broker:
```bash
kafka-server-start.sh config/server.properties
```

3. Create topics (if not auto-created):
```bash
kafka-topics.sh --create --topic flight-data-topic --bootstrap-server localhost:9092
```

## 🧪 Testing

Run the test suite:

```bash
mvn test
```

Test files are located in `src/test/java/` and include:
- Unit tests for services
- Integration tests for controllers
- Application startup tests

## 📁 Project Structure

```
ProjectA/
├── src/
│   ├── main/
│   │   ├── java/com/raw/ProjectA/
│   │   │   ├── aspect/              # AOP aspects (logging, etc.)
│   │   │   ├── config/              # Spring configurations (Security, Swagger, etc.)
│   │   │   ├── consumer/            # Kafka consumers
│   │   │   ├── controller/          # REST controllers
│   │   │   ├── exception/           # Custom exceptions
│   │   │   ├── model/               # JPA entities
│   │   │   ├── repository/          # Data access layer
│   │   │   ├── service/             # Business logic layer
│   │   │   ├── transformer/         # MapStruct mappers
│   │   │   ├── vo/                  # Value objects (DTOs)
│   │   │   ├── websocket/           # WebSocket configuration
│   │   │   └── ProjectAApplication.java
│   │   └── resources/
│   │       ├── application.properties
│   │       ├── static/              # Static web resources
│   │       └── templates/           # HTML templates
│   └── test/
│       └── java/com/raw/ProjectA/   # Unit and integration tests
├── pom.xml                          # Maven configuration
├── Dockerfile                       # Docker configuration
├── README.md                        # This file
└── target/                          # Build output
```

## 🔒 Security

The application uses Spring Security with:
- **Basic Authentication**: Default credentials (admin/pass) - Change in production
- **CORS Configuration**: Configurable in `SecurityConfig`
- **Actuator Security**: Secured endpoints with authentication

### Credentials (Development)
- Username: `admin`
- Password: `pass`

⚠️ **Change these credentials in production!**

## 🌐 Monitoring

Access health and metrics endpoints:

- **Health**: `http://localhost:8081/actuator/health`
- **Metrics**: `http://localhost:8081/actuator/metrics`
- **All Endpoints**: `http://localhost:8081/actuator`

## 📝 Logging

Logging is configured in `application.properties` with debug levels for:
- Spring Security
- MongoDB operations
- MongoDB driver protocol

## 🔧 Build and Deployment

### Build Options

1. **Development Build**:
```bash
mvn clean install -DskipTests
```

2. **Production Build**:
```bash
mvn clean install -Pproduction
```

3. **Generate Docker Image**:
```bash
mvn spring-boot:build-image -Dspring-boot.build-image.imageName=projecta:latest
```

## 📚 Dependencies Management

Update dependencies using Maven:

```bash
mvn dependency:resolve
mvn dependency:tree
```

## 🤝 Contributing

1. Create a feature branch: `git checkout -b feature/your-feature`
2. Commit your changes: `git commit -m 'Add your feature'`
3. Push to the branch: `git push origin feature/your-feature`
4. Submit a pull request

## 📄 License

[Add your license information here]

## 📧 Contact

For questions or support, contact the project maintainers.

---

**Last Updated**: April 2026
**Spring Boot Version**: 3.5.3
**Java Version**: 17

