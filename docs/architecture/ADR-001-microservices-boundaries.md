# ADR-001: Microservices Boundaries

## Status

Accepted

## Context

The CBSA monolithic CICS/COBOL application needs to be decomposed into microservices. The boundaries must align with business domains while respecting the existing CICS program call chains and data ownership patterns.

## Decision

We adopt four microservices bounded by domain:

| Service | Domain | Legacy Programs | Database |
|---------|--------|-----------------|----------|
| account-service | Account management | CREACC, INQACC, INQACCCU, UPDACC, DELACC, GETCOMPY, GETSCODE | bank_account, bank_control |
| customer-service | Customer management | CRECUST, INQCUST, UPDCUST, DELCUS, CRDTAGY1-5 | bank_customer |
| transaction-service | Transaction processing | DBCRFUN, XFRFUN | bank_proctran |
| batch-service | Batch processing | BANKDATA, JCL scripts | Read via REST APIs |

## Consequences

- Each service owns its database (database-per-service pattern)
- Cross-service data access goes through REST APIs
- Transfer operation requires Saga pattern for consistency
- Services are independently deployable and scalable
