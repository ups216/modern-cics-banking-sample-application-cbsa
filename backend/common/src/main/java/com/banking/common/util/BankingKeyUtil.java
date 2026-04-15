package com.banking.common.util;

public final class BankingKeyUtil {

    private BankingKeyUtil() {
        // Utility class
    }

    /**
     * Validates a UK sort code (6 digits).
     */
    public static boolean isValidSortCode(String sortcode) {
        return sortcode != null && sortcode.matches("\\d{6}");
    }

    /**
     * Validates an account number (8 digits).
     */
    public static boolean isValidAccountNumber(String accountNumber) {
        return accountNumber != null && accountNumber.matches("\\d{8}");
    }

    /**
     * Validates a customer number (up to 10 alphanumeric).
     */
    public static boolean isValidCustomerNumber(String customerNumber) {
        return customerNumber != null && customerNumber.matches("[A-Za-z0-9]{1,10}");
    }
}
