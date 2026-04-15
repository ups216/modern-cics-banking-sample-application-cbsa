package com.banking.account.controller;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
class AccountControllerTest {

    @Test
    void placeholderTest() {
        // TODO: Add controller integration tests
        assertTrue(true);
    }

    private static void assertTrue(boolean condition) {
        assert condition;
    }
}
