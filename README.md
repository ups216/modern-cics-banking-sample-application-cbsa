# Modern Banking

Cloud-native microservices architecture replacing the CICS Banking Sample Application (CBSA) from IBM Mainframe to x86 Linux.

## Architecture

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

## Documentation

- [Architecture Decision Records](docs/architecture/)
- [OpenAPI Specifications](docs/api/)
- [Migration Guide](docs/migration/)
- [Local Development Runbook](docs/runbooks/)
