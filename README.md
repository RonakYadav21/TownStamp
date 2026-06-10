# ❤️ TownStamp

TownStamp is a modern multi-tenant dating platform built using **Spring Boot**, **OpenAPI**, **PostgreSQL**, and . The application enables users to discover, connect, and interact with people within their city while maintaining complete tenant isolation through schema-based multi-tenancy.

## 🚀 Features

### 👤 User Management

* User Registration & Login
* OTP-Based Authentication
* JWT Authentication & Authorization
* Secure Password Encryption

### 🏙️ Multi-Tenant Architecture

* Each city has its own isolated database schema
* Dynamic city onboarding
* Automatic schema creation
* Tenant-specific data isolation

### 💕 Dating Platform Features

* User Profiles
* Match Discovery
* City-Based User Segregation
* Secure User Authentication
* Scalable Tenant Management

### 📄 API Documentation

* OpenAPI 3.0 Specification
* Swagger UI Integration
* Auto-generated API Contracts
* Interactive API Testing

### 🛠️ Database Management

* PostgreSQL Database
* Liquibase Database Versioning
* Automatic Schema Migration
* Tenant-Specific Database Initialization

---

## 🏗️ Technology Stack

### Backend

* Java 21
* Spring Boot 3.x
* Spring Security
* Spring Data JPA
* Hibernate

### API Documentation

* OpenAPI 3.0
* SpringDoc OpenAPI
* Swagger UI

### Database

* PostgreSQL
* Liquibase

### Security

* JWT Authentication
* Role-Based Authorization
* Spring Security

### Build Tool

* Maven

---

## 📂 Project Architecture

```text
TownStamp
│
├── Controllers
├── OpenAPI Generated APIs
├── Delegates
├── Services
├── Repositories
├── Security
├── Multi-Tenancy Configuration
├── Liquibase Migrations
└── Database Schemas
```

### Request Flow

```text
Client
   ↓
OpenAPI Controller
   ↓
Delegate Implementation
   ↓
Service Layer
   ↓
Repository Layer
   ↓
PostgreSQL Database
```

---

## 🏢 Multi-Tenancy Implementation

TownStamp uses **Schema-Based Multi-Tenancy**.

Example:

```text
public
├── city_registry

schema_indore
├── users
├── profiles
└── matches

schema_bhopal
├── users
├── profiles
└── matches
```

Each city receives its own isolated schema, ensuring complete data separation between tenants.

---

## 🔐 Authentication

The application uses:

* JWT Tokens
* Spring Security
* Role-Based Access Control

Supported Roles:

* ADMIN
* USER

---

## 📖 API Documentation

After starting the application:

### OpenAPI JSON

```text
http://localhost:8080/v3/api-docs
```

### Swagger UI

```text
http://localhost:8080/swagger-ui/index.html
```

Swagger UI provides:

* Endpoint Documentation
* Request/Response Schemas
* API Testing Interface
* Authentication Support

---

### Build Project

```bash
mvn clean install
```

### Run Application

```bash
mvn spring-boot:run
```

Or

```bash
java -jar target/townstamp.jar
```

---

## 🗄️ Database Migration

Liquibase automatically executes migrations during application startup.

Migration files are located under:

```text
src/main/resources/db/changelog
```

Features:

* Version-Controlled Database Changes
* Automatic Schema Updates
* Tenant Schema Initialization

---

## 📌 Key Concepts Used

* OpenAPI Code Generation
* Spring Boot REST APIs
* JWT Authentication
* PostgreSQL
* Liquibase
* Schema-Based Multi-Tenancy
* Dependency Injection
* Layered Architecture
* Swagger Documentation






