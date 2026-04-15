# Local Development Runbook

## Prerequisites

- Java 17 (Eclipse Temurin recommended)
- Maven 3.9+
- Node.js 20 LTS
- Docker & Docker Compose

## Starting PostgreSQL

```bash
docker-compose up postgres
```

This creates three databases: `banking_account`, `banking_customer`, `banking_transaction`.

## Running Backend Services

Each service can be started independently:

```bash
# Account Service (port 8081)
cd backend/account-service && mvn spring-boot:run

# Customer Service (port 8082)
cd backend/customer-service && mvn spring-boot:run

# Transaction Service (port 8083)
cd backend/transaction-service && mvn spring-boot:run

# Batch Service (port 8084)
cd backend/batch-service && mvn spring-boot:run

# API Gateway (port 8080)
cd backend/api-gateway && mvn spring-boot:run
```

## Running Frontend

```bash
cd frontend
npm install
npm run dev
```

Frontend runs on http://localhost:3000 with Vite proxy to API Gateway.

## Running All Services with Docker Compose

```bash
docker-compose up
```

## Useful Endpoints

| Service | URL |
|---------|-----|
| API Gateway | http://localhost:8080 |
| Account API Docs | http://localhost:8081/swagger-ui.html |
| Customer API Docs | http://localhost:8082/swagger-ui.html |
| Transaction API Docs | http://localhost:8083/swagger-ui.html |
| Gateway Health | http://localhost:8080/actuator/health |
| Frontend | http://localhost:3000 |
