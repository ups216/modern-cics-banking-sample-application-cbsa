package com.banking.account.dto;

import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AccountUpdateRequest {

    @Size(max = 10)
    private String customerNumber;

    @Size(max = 8)
    private String accountType;

    private BigDecimal interestRate;

    private BigDecimal overdraftLimit;

    private BigDecimal availableBalance;

    private BigDecimal actualBalance;
}
