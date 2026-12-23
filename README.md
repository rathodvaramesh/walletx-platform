# 💳 WalletX Platform

### Digital Wallet & Payment Management System

WalletX is a full-stack digital wallet simulation built using **Java, Spring Boot, Microservices, Angular, and PostgreSQL**.

The project focuses on learning and implementing enterprise backend development concepts through practical development.

> **Project Status:** 🚧 In Development  
> **Scope:** Educational simulation only. WalletX does not process real payments.

## 🎯 Project Objectives

- Build independently deployable Spring Boot microservices.
- Implement secure REST APIs.
- Learn service-to-service communication.
- Understand database transactions and distributed transactions.
- Implement event-driven communication.
- Develop an Angular frontend.
- Practice testing, debugging, and deployment.

## 🛠️ Technology Stack

| Technology | Purpose | Status |
|---|---|---|
| Java 21 | Backend programming | In use |
| Spring Boot | REST API development | In use |
| Spring Cloud OpenFeign | Synchronous service-to-service HTTP communication | Implemented and tested |
| Spring Data JPA / Hibernate | Database persistence | In use in Wallet Service |
| PostgreSQL 17 | Relational database | In use |
| Angular | Frontend application | In development |
| Maven | Build and dependency management | In use |
| GitHub | Version control | In use |
| Spring Security | Authentication and authorization | Planned |
| Apache Kafka | Asynchronous messaging | Planned |
| Docker | Containerization | Planned |

## 🏗️ Microservices

| Service | Responsibility | Local port | Status |
|---|---|---|---|
| Wallet Service | Wallet creation, wallet details and balance persistence | `8082` | Implemented, ongoing development |
| Transaction Service | Transaction domain and Wallet Service integration | `8083` | Running; Feign wallet lookup tested |
| User Service | User registration and profiles | TBD | Planned |
| Notification Service | Transaction notifications | TBD | Planned |
| API Gateway | API routing and security | TBD | Planned |

Each service owns its data. Local databases are named `walletdb` and `transactiondb`; having separate databases does not imply that transaction persistence or transfers are finished.

## 📂 Project Structure

- **frontend/**: Angular application
- **backend/wallet-service/**: Spring Boot Wallet Service
- **backend/transaction-service/**: Spring Boot Transaction Service
- **infrastructure/**: Planned Docker and environment configuration
- **docs/**: Planned architecture and technical documentation

Some directories will be added progressively.

## 🔌 Available Backend APIs

The following endpoints have been tested locally. The base URLs are **development-only** and are not publicly hosted yet.

| Service | Method | Endpoint | Status |
|---|---|---|---|
| Wallet Service | GET | `http://localhost:8082/api/wallet/status` | ✅ Tested |
| Wallet Service | POST | `http://localhost:8082/api/wallet/create` | ✅ Tested |
| Transaction Service | GET | `http://localhost:8083/api/transactions/wallet/{walletId}` | ✅ Tested |

### Create a wallet

**Request**

```http
POST http://localhost:8082/api/wallet/create
Content-Type: application/json

{
  "userId": 101,
  "balance": 0,
  "currency": "INR",
  "status": "ACTIVE"
}
```

**Observed response** (HTTP `200 OK`)

```json
{
  "balance": 0,
  "currency": "INR",
  "id": 1,
  "status": "ACTIVE",
  "userId": 101
}
```

This is a learning API. In a secure implementation, the backend must control initial balances and status instead of trusting client-provided values.

### Retrieve wallet details through Transaction Service

```http
GET http://localhost:8083/api/transactions/wallet/1
```

The `walletId` path parameter identifies the wallet to retrieve. Transaction Service calls Wallet Service using OpenFeign and maps the returned JSON into its own `WalletResponse` DTO.

**Important:** The sample wallet ID `1` comes from an earlier local creation test. Use an ID that exists in the target environment. No specific response body for this endpoint is documented here because only successful integration testing has been confirmed.

### Wallet Service status

```http
GET http://localhost:8082/api/wallet/status
```

This endpoint has been tested locally; its exact response payload is not specified here.

## 🔁 Service-to-Service Communication

Current tested flow:

1. Client sends `GET /api/transactions/wallet/{walletId}` to Transaction Service (`8083`).
2. `TransactionController` calls `TransactionService`.
3. `TransactionService` invokes the injected `WalletClient` interface.
4. Spring Cloud OpenFeign sends an HTTP GET request to Wallet Service (`8082`).
5. Wallet Service retrieves the requested wallet from its database and returns data.
6. Feign decodes the JSON into Transaction Service's `WalletResponse` DTO.

The Feign URL currently targets `http://localhost:8082` for local development. It must be externalized for cloud deployment. Transaction Service does **not** query `walletdb` directly.

## 🖥️ Angular Integration Notes

For local development, configure separate API base URLs:

| API | Local base URL |
|---|---|
| Wallet | `http://localhost:8082` |
| Transaction | `http://localhost:8083` |

- Keep URLs in Angular environment configuration rather than hardcoding them across components.
- Use Angular services to call the documented REST endpoints.
- Configure backend CORS for the Angular development origin before browser-based integration.
- `localhost` works only when the browser can reach the backend on the same machine. **A collaborator on another laptop cannot call these local URLs.** Public deployment is still pending.
- Until a shared backend is deployed, UI work can proceed using mock responses that follow the API contract.
- Avoid using real personal or financial information in this educational project.

## 🔥 Key Concepts

| Concept | Progress |
|---|---|
| Spring IoC and constructor injection | Practiced |
| REST API development | Implemented and tested |
| Spring Data JPA and Hibernate | Wallet creation persisted and verified in PostgreSQL |
| Database transactions and rollback | Learning / further practice pending |
| Microservices architecture | Two services running locally |
| OpenFeign communication | ✅ Implemented and tested |
| Circuit breakers and retries | Planned |
| Saga Pattern and distributed transactions | Planned |
| Event-driven architecture | Planned |
| JWT authentication | Planned |
| Unit and integration test suites | Planned |

## 🚀 Development Roadmap

1. ✅ Project setup and GitHub integration
2. 🟡 Wallet Service development (initial API and persistence implemented)
3. ✅ Initial PostgreSQL integration
4. 🟡 Transaction Service development (Feign wallet lookup implemented; transfers pending)
5. ✅ First synchronous service-to-service communication
6. ⬜ Distributed transaction handling
7. ⬜ API Gateway and security
8. 🟡 Angular frontend development
9. ⬜ Testing, hardening and deployment

## 📌 Current Progress

- [x] Development environment configured
- [x] PostgreSQL connection verified
- [x] Spring Boot Wallet Service started
- [x] Spring Boot Transaction Service started
- [x] Initial REST APIs tested
- [x] Wallet creation saved to PostgreSQL and verified
- [x] OpenFeign integration tested between services
- [ ] Transfer processing and transaction history
- [ ] Authentication and authorization
- [ ] Production-safe API validation and error handling
- [ ] Angular frontend completed
- [ ] Shared cloud backend deployed

## 📚 Learning Approach

**Understand → Implement → Execute → Debug → Test → Document**

> **Note:** WalletX is an educational project using simulated balances and transactions. It does not process real payments. Do not expose the current development APIs publicly without appropriate authentication, validation and security controls.
