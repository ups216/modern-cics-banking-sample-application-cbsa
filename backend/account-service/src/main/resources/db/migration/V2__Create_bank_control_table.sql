CREATE TABLE bank_control (
    name        VARCHAR(32)     PRIMARY KEY,
    value_num   INTEGER         DEFAULT 0,
    value_str   VARCHAR(40),
    updated_at  TIMESTAMP       NOT NULL DEFAULT NOW()
);
