package com.banking.customer.exception;

public class CustomerNotFoundException extends RuntimeException {

    public CustomerNotFoundException(String sortcode, String customerNumber) {
        super(String.format("Customer not found: %s/%s", sortcode, customerNumber));
    }
}
