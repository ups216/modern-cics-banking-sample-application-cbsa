package com.banking.common.util;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BankingKeyUtilTest {

    @Test
    void isValidSortCode_valid() {
        assertTrue(BankingKeyUtil.isValidSortCode("123456"));
    }

    @Test
    void isValidSortCode_invalid_tooShort() {
        assertFalse(BankingKeyUtil.isValidSortCode("12345"));
    }

    @Test
    void isValidSortCode_invalid_nonNumeric() {
        assertFalse(BankingKeyUtil.isValidSortCode("12345a"));
    }

    @Test
    void isValidAccountNumber_valid() {
        assertTrue(BankingKeyUtil.isValidAccountNumber("12345678"));
    }

    @Test
    void isValidAccountNumber_invalid() {
        assertFalse(BankingKeyUtil.isValidAccountNumber("1234567"));
    }

    @Test
    void isValidCustomerNumber_valid() {
        assertTrue(BankingKeyUtil.isValidCustomerNumber("CUST001"));
    }

    @Test
    void isValidCustomerNumber_invalid_empty() {
        assertFalse(BankingKeyUtil.isValidCustomerNumber(""));
    }
}
