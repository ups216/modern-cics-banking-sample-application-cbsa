package com.banking.transaction.exception;

public class TransactionException extends RuntimeException {

    private final String code;

    public TransactionException(String message) {
        super(message);
        this.code = "TRANSACTION_ERROR";
    }

    public TransactionException(String code, String message) {
        super(message);
        this.code = code;
    }

    public String getCode() {
        return code;
    }
}
