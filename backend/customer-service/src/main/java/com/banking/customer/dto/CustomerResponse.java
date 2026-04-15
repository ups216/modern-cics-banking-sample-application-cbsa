package com.banking.customer.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CustomerResponse {

    private Long id;
    private String sortcode;
    private String customerNumber;
    private String name;
    private String address;
    private LocalDate dateOfBirth;
    private Integer creditScore;
    private LocalDate csReviewDate;
}
