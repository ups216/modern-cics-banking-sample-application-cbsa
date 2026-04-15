package com.banking.customer.service;

import com.banking.customer.dto.CustomerCreateRequest;
import com.banking.customer.dto.CustomerResponse;
import com.banking.customer.dto.CustomerUpdateRequest;
import com.banking.customer.exception.CustomerNotFoundException;
import com.banking.customer.model.BankCustomer;
import com.banking.customer.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository customerRepository;

    public List<CustomerResponse> listCustomers() {
        // TODO: migrate from CustomerResource.getCustomers() — JAX-RS → Spring MVC
        return customerRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    public CustomerResponse getCustomer(String sortcode, String customerNumber) {
        // TODO: migrate from COBOL INQCUST — customer inquiry logic
        BankCustomer customer = customerRepository.findBySortcodeAndCustomerNumber(sortcode, customerNumber)
                .orElseThrow(() -> new CustomerNotFoundException(sortcode, customerNumber));
        return toResponse(customer);
    }

    @Transactional
    public CustomerResponse createCustomer(CustomerCreateRequest request) {
        // TODO: migrate from COBOL CRECUST — create customer logic
        BankCustomer customer = new BankCustomer();
        customer.setSortcode(request.getSortcode());
        customer.setCustomerNumber(request.getCustomerNumber());
        customer.setName(request.getName());
        customer.setAddress(request.getAddress());
        customer.setDateOfBirth(request.getDateOfBirth());
        customer.setCreditScore(0);
        BankCustomer saved = customerRepository.save(customer);
        return toResponse(saved);
    }

    @Transactional
    public CustomerResponse updateCustomer(String sortcode, String customerNumber, CustomerUpdateRequest request) {
        // TODO: migrate from COBOL UPDCUST — update customer logic
        BankCustomer customer = customerRepository.findBySortcodeAndCustomerNumber(sortcode, customerNumber)
                .orElseThrow(() -> new CustomerNotFoundException(sortcode, customerNumber));
        if (request.getName() != null) {
            customer.setName(request.getName());
        }
        if (request.getAddress() != null) {
            customer.setAddress(request.getAddress());
        }
        if (request.getDateOfBirth() != null) {
            customer.setDateOfBirth(request.getDateOfBirth());
        }
        BankCustomer saved = customerRepository.save(customer);
        return toResponse(saved);
    }

    @Transactional
    public void deleteCustomer(String sortcode, String customerNumber) {
        // TODO: migrate from COBOL DELCUS — delete customer logic
        BankCustomer customer = customerRepository.findBySortcodeAndCustomerNumber(sortcode, customerNumber)
                .orElseThrow(() -> new CustomerNotFoundException(sortcode, customerNumber));
        customerRepository.delete(customer);
    }

    private CustomerResponse toResponse(BankCustomer customer) {
        return new CustomerResponse(
                customer.getId(),
                customer.getSortcode(),
                customer.getCustomerNumber(),
                customer.getName(),
                customer.getAddress(),
                customer.getDateOfBirth(),
                customer.getCreditScore(),
                customer.getCsReviewDate()
        );
    }
}
