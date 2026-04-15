CREATE TABLE bank_customer (
    id              BIGSERIAL       PRIMARY KEY,
    sortcode        VARCHAR(6)      NOT NULL,
    customer_number VARCHAR(10)     NOT NULL,
    name            VARCHAR(60)     NOT NULL,
    address         VARCHAR(160),
    date_of_birth   DATE,
    credit_score    INTEGER         DEFAULT 0,
    cs_review_date  DATE,
    created_at      TIMESTAMP       NOT NULL DEFAULT NOW(),
    updated_at      TIMESTAMP       NOT NULL DEFAULT NOW(),
    CONSTRAINT uk_customer_key UNIQUE (sortcode, customer_number)
);
