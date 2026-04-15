# Migration Guide

This document tracks the migration progress from the CBSA mainframe system to the modern banking architecture.

## Source → Target Mapping

### COBOL Programs → Java Service Methods

| COBOL Program | Target Service | Target Method | REST Endpoint |
|---------------|---------------|---------------|---------------|
| CREACC | account-service | `AccountService.createAccount()` | `POST /api/v1/accounts` |
| INQACC | account-service | `AccountService.getAccount()` | `GET /api/v1/accounts/{sortcode}/{number}` |
| INQACCCU | account-service | `AccountService.getAccountsByCustomer()` | `GET /api/v1/accounts/customer/{customerNumber}` |
| UPDACC | account-service | `AccountService.updateAccount()` | `PUT /api/v1/accounts/{sortcode}/{number}` |
| DELACC | account-service | `AccountService.deleteAccount()` | `DELETE /api/v1/accounts/{sortcode}/{number}` |
| CRECUST | customer-service | `CustomerService.createCustomer()` | `POST /api/v1/customers` |
| INQCUST | customer-service | `CustomerService.getCustomer()` | `GET /api/v1/customers/{sortcode}/{number}` |
| UPDCUST | customer-service | `CustomerService.updateCustomer()` | `PUT /api/v1/customers/{sortcode}/{number}` |
| DELCUS | customer-service | `CustomerService.deleteCustomer()` | `DELETE /api/v1/customers/{sortcode}/{number}` |
| DBCRFUN | transaction-service | `TransactionService.debitCredit()` | `POST /api/v1/transactions/debit-credit` |
| XFRFUN | transaction-service | `TransactionService.transfer()` | `POST /api/v1/transactions/transfer` |
| CRDTAGY1-5 | customer-service | `CreditScoreService.calculateScore()` | `POST /api/v1/customers/{sortcode}/{number}/credit-score` |
| GETCOMPY | account-service | `BankInfoService.getCompanyName()` | `GET /api/v1/bank/company-name` |
| GETSCODE | account-service | `BankInfoService.getSortCode()` | `GET /api/v1/bank/sort-code` |

### BMS Mapsets → React Pages

| BMS Map | React Page | Route |
|---------|-----------|-------|
| BNK1MAI | `HomePage` | `/` |
| BNK1CAM | `CreateAccountPage` | `/accounts/create` |
| BNK1CCM | `CreateCustomerPage` | `/customers/create` |
| BNK1DAM | `DeleteAccountPage` | `/accounts/delete` |
| BNK1DCM | `DeleteCustomerPage` | `/customers/delete` |
| BNK1TFM | `TransferPage` | `/transactions/transfer` |
| BNK1UAM | `UpdateAccountPage` | `/accounts/update` |
| BNK1ACC | `AccountMenuPage` | `/accounts` |

### Data Migration: Db2 + VSAM → PostgreSQL

| Original | Target Table | Key Changes |
|----------|-------------|-------------|
| Db2 ACCOUNT | `bank_account` | CHAR→VARCHAR; add auto-increment ID; add timestamps |
| Db2 CONTROL | `bank_control` | Minimal changes |
| Db2 PROCTRAN | `bank_proctran` | Same type adjustments |
| VSAM CUSTOMER | `bank_customer` | VSAM→relational; composite key; add indexes |
