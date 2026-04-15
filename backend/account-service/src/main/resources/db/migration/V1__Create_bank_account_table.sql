CREATE TABLE bank_account (
    id              BIGSERIAL       PRIMARY KEY,
    sortcode        VARCHAR(6)      NOT NULL,
    account_number  VARCHAR(8)      NOT NULL,
    customer_number VARCHAR(10)     NOT NULL,
    account_type    VARCHAR(8)      NOT NULL,
    interest_rate   DECIMAL(6,2)    NOT NULL DEFAULT 0.00,
    opened_date     DATE            NOT NULL,
    overdraft_limit DECIMAL(12,2)   NOT NULL DEFAULT 0.00,
    last_stmt_date  DATE,
    next_stmt_date  DATE,
    available_balance DECIMAL(12,2) NOT NULL DEFAULT 0.00,
    actual_balance  DECIMAL(12,2)   NOT NULL DEFAULT 0.00,
    created_at      TIMESTAMP       NOT NULL DEFAULT NOW(),
    updated_at      TIMESTAMP       NOT NULL DEFAULT NOW(),
    CONSTRAINT uk_account_key UNIQUE (sortcode, account_number)
);

CREATE INDEX idx_account_customer ON bank_account (customer_number);
