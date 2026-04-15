package com.banking.transaction.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DebitCreditRequest {

    @NotBlank
    @Pattern(regexp = "\\d{6}", message = "Sort code must be 6 digits")
    private String sortcode;

    @NotBlank
    @Pattern(regexp = "\\d{8}", message = "Account number must be 8 digits")
    private String accountNumber;

    @NotNull
    @Positive
    private BigDecimal amount;

    @NotBlank
    @Pattern(regexp = "CR|DR", message = "Type must be CR (credit) or DR (debit)")
    private String type;

    private String description;
}
