package com.banking.account.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AccountResponse {

    private Long id;
    private String sortcode;
    private String accountNumber;
    private String customerNumber;
    private String accountType;
    private BigDecimal interestRate;
    private LocalDate openedDate;
    private BigDecimal overdraftLimit;
    private LocalDate lastStmtDate;
    private LocalDate nextStmtDate;
    private BigDecimal availableBalance;
    private BigDecimal actualBalance;
}
