CREATE TABLE bank_proctran (
    id                  BIGSERIAL       PRIMARY KEY,
    sortcode            VARCHAR(6)      NOT NULL,
    transaction_number  VARCHAR(8)      NOT NULL,
    transaction_date    DATE            NOT NULL,
    transaction_time    TIME            NOT NULL,
    reference_number    VARCHAR(12),
    transaction_type    VARCHAR(3)      NOT NULL,
    description         VARCHAR(40),
    amount              DECIMAL(12,2)   NOT NULL DEFAULT 0.00,
    created_at          TIMESTAMP       NOT NULL DEFAULT NOW(),
    CONSTRAINT uk_proctran_key UNIQUE (sortcode, transaction_number)
);
