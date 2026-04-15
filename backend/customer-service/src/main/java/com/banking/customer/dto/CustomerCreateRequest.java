package com.banking.customer.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CustomerCreateRequest {

    @NotBlank
    @Pattern(regexp = "\\d{6}", message = "Sort code must be 6 digits")
    private String sortcode;

    @NotBlank
    @Size(max = 10)
    private String customerNumber;

    @NotBlank
    @Size(max = 60)
    private String name;

    @Size(max = 160)
    private String address;

    private LocalDate dateOfBirth;
}
