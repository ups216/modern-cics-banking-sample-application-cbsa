package com.banking.transaction.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TransactionResponse {

    private Long id;
    private String sortcode;
    private String transactionNumber;
    private LocalDate transactionDate;
    private LocalTime transactionTime;
    private String referenceNumber;
    private String transactionType;
    private String description;
    private BigDecimal amount;
}
