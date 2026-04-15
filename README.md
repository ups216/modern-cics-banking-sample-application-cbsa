# Modern Banking — Mainframe Modernization Demo

> This project is a **mainframe modernization demonstration** that transforms the IBM CICS Banking Sample Application (CBSA) from a traditional mainframe architecture (z/OS, CICS, COBOL, Db2, VSAM) to a cloud-native microservices architecture on x86 Linux.

## Original Project

This project is the modernized version of the **CICS Banking Sample Application (CBSA)**:

- **Original Source**: [github.com/IBM/cics-banking-sample-application-cbsa](https://github.com/IBM/cics-banking-sample-application-cbsa)
- **Modernized Repository**: [github.com/ups216/modern-cics-banking-sample-application-cbsa](https://github.com/ups216/modern-cics-banking-sample-application-cbsa)

The original CBSA is an IBM sample application demonstrating CICS Transaction Server capabilities on z/OS, featuring COBOL business programs, BMS 3270 terminal maps, JAX-RS REST APIs, Db2/VSAM data access, and JCL batch processing.

## Modernization Overview

| Aspect | Before (Mainframe) | After (Modern) |
|--------|-------------------|----------------|
| **Runtime** | CICS Transaction Server on z/OS | Spring Boot 3.x on x86 Linux |
| **Business Logic** | 29 COBOL Programs | Java 17 / Spring Services |
| **Data Structures** | 37 COBOL Copybooks | JPA Entities / DTOs |
| **UI** | 9 BMS Mapsets (3270 Terminal) | React + TypeScript + Ant Design SPA |
| **Database** | Db2 + VSAM KSDS | PostgreSQL |
| **Batch** | 102 JCL Scripts | Spring Batch + GitHub Actions |
| **Integration** | z/OS Connect EE | Spring Cloud Gateway |
| **Deployment** | z/OS LPAR | Docker / Kubernetes |

## Key Planning Documents

| Document | Description |
|----------|-------------|
| [Overall Planning](.asdm/workspace/planning/01-overall-planning.md) | End-to-end migration plan: scope, original architecture analysis, technology replacement matrix, 5-phase migration steps, COBOL→Java mapping, BMS→React mapping, data migration strategy |
| [Target Architecture](.asdm/workspace/planning/02-target-architecture.md) | Detailed target architecture: service catalog, database schema design, API contracts, port mapping, Maven structure, placeholder code specs, naming conventions, scaffolding checklist |

## Architecture

```
                    ┌──────────────┐
                    │  React SPA   │
                    │  :3000       │
                    └──────┬───────┘
                           │ /api/v1/*
                    ┌──────▼───────┐
                    │ API Gateway  │
                    │ Spring Cloud │
                    │ :8080        │
                    └──────┬───────┘
              ┌────────────┼────────────┐
      ┌───────▼──────┐ ┌──▼────────┐ ┌──▼────────────┐
      │ Account Svc  │ │ Customer  │ │ Transaction   │
      │ :8081        │ │ Service   │ │ Service       │
      │              │ │ :8082     │ │ :8083         │
      └───────┬──────┘ └──┬────────┘ └──┬────────────┘
              │           │              │
      ┌───────▼──────┐ ┌──▼────────┐ ┌──▼────────────┐
      │ bank_account │ │ bank_     │ │ bank_proctran │
      │ bank_control │ │ customer  │ │               │
      └──────────────┘ └───────────┘ └───────────────┘
```

- **API Gateway** (Spring Cloud Gateway) — :8080
- **Account Service** (Spring Boot) — :8081
- **Customer Service** (Spring Boot) — :8082
- **Transaction Service** (Spring Boot) — :8083
- **Batch Service** (Spring Boot + Spring Batch) — :8084
- **Frontend** (React + TypeScript + Ant Design) — :3000
- **PostgreSQL** — :5432

## Quick Start

### Prerequisites

- Java 17+
- Maven 3.9+
- Node.js 20 LTS
- Docker & Docker Compose

### Build

```bash
# Build all backend services
mvn clean package

# Build frontend
cd frontend
npm install
npm run build
```

### Run with Docker Compose

```bash
docker-compose up
```

### Run Locally (Development)

```bash
# Start PostgreSQL
docker-compose up postgres

# Start services individually
cd backend/account-service && mvn spring-boot:run
cd backend/customer-service && mvn spring-boot:run
cd backend/transaction-service && mvn spring-boot:run
cd backend/batch-service && mvn spring-boot:run
cd backend/api-gateway && mvn spring-boot:run

# Start frontend
cd frontend && npm run dev
```

## API Endpoints

| Service | Base Path | Port |
|---------|-----------|------|
| API Gateway | `/api/v1/*` | 8080 |
| Account | `/api/v1/accounts` | 8081 |
| Customer | `/api/v1/customers` | 8082 |
| Transaction | `/api/v1/transactions` | 8083 |
| Batch | `/api/v1/batch` | 8084 |

## Legacy-to-Modern Mapping

### COBOL Programs → Microservice Methods

| COBOL Program | Service | REST Endpoint |
|---------------|---------|---------------|
| CREACC | account-service | `POST /api/v1/accounts` |
| INQACC | account-service | `GET /api/v1/accounts/{sortcode}/{number}` |
| UPDACC | account-service | `PUT /api/v1/accounts/{sortcode}/{number}` |
| DELACC | account-service | `DELETE /api/v1/accounts/{sortcode}/{number}` |
| CRECUST | customer-service | `POST /api/v1/customers` |
| INQCUST | customer-service | `GET /api/v1/customers/{sortcode}/{number}` |
| XFRFUN | transaction-service | `POST /api/v1/transactions/transfer` |
| DBCRFUN | transaction-service | `POST /api/v1/transactions/debit-credit` |

### BMS Mapsets → React Pages

| BMS Map | React Page | Route |
|---------|-----------|-------|
| BNK1MAI (Main Menu) | HomePage | `/` |
| BNK1CAM (Create Account) | CreateAccountPage | `/accounts/create` |
| BNK1CCM (Create Customer) | CreateCustomerPage | `/customers/create` |
| BNK1TFM (Transfer Funds) | TransferPage | `/transactions/transfer` |
| BNK1DAM (Delete Account) | DeleteAccountPage | `/accounts/delete` |
| BNK1DCM (Delete Customer) | DeleteCustomerPage | `/customers/delete` |
| BNK1UAM (Update Account) | UpdateAccountPage | `/accounts/update` |
| BNK1ACC (Account Menu) | AccountMenuPage | `/accounts` |

## Documentation

- [Architecture Decision Records](docs/architecture/)
- [OpenAPI Specifications](docs/api/)
- [Migration Guide](docs/migration/)
- [Local Development Runbook](docs/runbooks/)
