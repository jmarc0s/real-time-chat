# Real Time Chat

A real-time chat application built with **Java 21** and **Spring Boot**, designed to demonstrate modern backend development practices such as WebSocket communication, Clean Architecture, containerization, and automated testing.

The project focuses on building a scalable and maintainable backend capable of handling real-time messaging while following clean software design principles.

---

# Features

## Core Features

* Real-time messaging using WebSocket
* Persistent message history
* Global exception handling
* Unit tests with JUnit and Mockito
* Dockerized environment

---

# Technologies

## Backend

* Java 21
* Spring Boot
* Spring Web
* Spring Data JPA
* Spring WebSocket
* MariaDB
* Swagger / OpenAPI

## Testing

* JUnit 5
* Mockito

## DevOps

* Docker
* Docker Compose

---

# Architecture

This project follows a simplified version of Clean Architecture.

```text
Controller
    ↓
Use Case
    ↓
Repository Interface
    ↓
Infrastructure
    ↓
Database
```

---

# Layer Responsibilities

## Domain

Contains the core business entities.

Examples:

* Room
* Message

---

## Application

Contains the business rules and use cases.

Examples:

* CreateRoomUseCases
* GetMessagesByRoomIdUseCase
* SendMessageUseCase

---

## Infrastructure

Contains external implementations.

Examples:

* JPA repositoriess
* WebSocket configuration
* Database entities

---

## Interfaces

Contains the HTTP and WebSocket entry points.

Examples:

* REST Controllers
* WebSocket Controllers
* DTOs
* Exception handlers

---

# Message Flow

```text
Client
    ↓
WebSocket
    ↓
Business Layer
    ↓
Persist Message
    ↓
Deliver Message
```

# Running the Project

## Requirements

* Docker
* Docker Compose

---

## Run with Docker Compose

```bash
docker compose up --build
```

The following services will be started:

* app
* mariadb

---

# Environment Variables

| Variable                    | Default Value |
| --------------------------- | ------------- |
| APP_PORT                    | 8080          |
| SERVER_SERVLET_CONTEXT_PATH | /api          |
| SPRING_APPLICATION_NAME     | real-time-chat|
| DATABASE_HOST               | mariadb       |
| DATABASE_PORT               | 3306          |
| DATABASE_EXTERNAL_PORT      | 3306          |
| DATABASE_NAME               | real_time_chat|
| DATABASE_USERNAME           | root          |
| DATABASE_PASSWORD           | root          |
| DDL_AUTO                    | update        |
| SHOW_SQL                    | true          |
| FORMAT_SQL                  | true          |
| HIBERNATE_SQL_LOG_LEVEL     | DEBUG         |

---

# REST API

| Method | Endpoint                             | Description                   |
| ------ | ------------------------------------ | ----------------------------- |
| GET    | /api/rooms                           | List rooms                    |
| POST   | /api/rooms                           | Create room                   |
| POST   | /api/rooms/{id}                      | List room by id               |
| GET    | /api/rooms/{id}/messages             | List room's messages          |
| POST   | /api/rooms/{id}/messages             | Send a message                |
| POST   | /api/rooms/{id}/messages/{message_id}| List a message by id          |

---

# WebSocket

The application uses **STOMP over WebSocket** for real-time communication.

Example destination:

```
api/ws
```

Clients subscribe to receive messages from their conversations.

---

# Swagger

```
/api/swagger-ui/index.html
```

---

# Exception Handling

A centralized exception handler provides consistent API responses.

Examples:

* Resource Not Found
* Conflict

---

# Tests

Unit tests cover the application's main business rules using:

* JUnit 5
* Mockito

Examples:

* Save message
* List messages
* Exception scenarios

---

# Docker Volumes

Docker volumes are used to persist:

* MariaDB data

This allows containers to be recreated without losing stored conversations.

---

# Future Improvements

Possible future enhancements:

* Read receipts
* Typing indicators
* Online/offline status
* File sharing
* Push notifications
* End-to-end encryption
* Integration tests
* CI/CD pipeline

---

# Learning Goals

This project was created to practice:

* WebSocket communication
* Spring Boot
* Real-time systems
* Clean Architecture
* Automated testing
* Docker containerization
* REST API design
* Backend software engineering
