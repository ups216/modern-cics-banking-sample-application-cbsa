package com.banking.account.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AccountCreateRequest {

    @NotBlank
    @Pattern(regexp = "\\d{6}", message = "Sort code must be 6 digits")
    private String sortcode;

    @NotBlank
    @Pattern(regexp = "\\d{8}", message = "Account number must be 8 digits")
    private String accountNumber;

    @NotBlank
    @Size(max = 10)
    private String customerNumber;

    @NotBlank
    @Size(max = 8)
    private String accountType;

    private BigDecimal interestRate;

    private BigDecimal overdraftLimit;
}
