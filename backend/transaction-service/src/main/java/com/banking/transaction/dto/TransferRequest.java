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
public class TransferRequest {

    @NotBlank
    @Pattern(regexp = "\\d{6}", message = "From sort code must be 6 digits")
    private String fromSortcode;

    @NotBlank
    @Pattern(regexp = "\\d{8}", message = "From account number must be 8 digits")
    private String fromAccountNumber;

    @NotBlank
    @Pattern(regexp = "\\d{6}", message = "To sort code must be 6 digits")
    private String toSortcode;

    @NotBlank
    @Pattern(regexp = "\\d{8}", message = "To account number must be 8 digits")
    private String toAccountNumber;

    @NotNull
    @Positive
    private BigDecimal amount;

    private String description;
}
