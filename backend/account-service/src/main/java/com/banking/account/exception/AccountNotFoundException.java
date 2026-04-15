package com.banking.account.exception;

public class AccountNotFoundException extends RuntimeException {

    public AccountNotFoundException(String sortcode, String accountNumber) {
        super(String.format("Account not found: %s/%s", sortcode, accountNumber));
    }
}
