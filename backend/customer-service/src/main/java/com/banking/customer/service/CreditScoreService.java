package com.banking.customer.service;

import com.banking.customer.dto.CustomerResponse;
import com.banking.customer.exception.CustomerNotFoundException;
import com.banking.customer.model.BankCustomer;
import com.banking.customer.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class CreditScoreService {

    private final CustomerRepository customerRepository;

    public CustomerResponse calculateCreditScore(String sortcode, String customerNumber) {
        // TODO: migrate from COBOL CRDTAGY1-5 — credit score calculation logic
        BankCustomer customer = customerRepository.findBySortcodeAndCustomerNumber(sortcode, customerNumber)
                .orElseThrow(() -> new CustomerNotFoundException(sortcode, customerNumber));
        customer.setCreditScore(0);
        customer.setCsReviewDate(LocalDate.now());
        BankCustomer saved = customerRepository.save(customer);
        return new CustomerResponse(
                saved.getId(),
                saved.getSortcode(),
                saved.getCustomerNumber(),
                saved.getName(),
                saved.getAddress(),
                saved.getDateOfBirth(),
                saved.getCreditScore(),
                saved.getCsReviewDate()
        );
    }
}
