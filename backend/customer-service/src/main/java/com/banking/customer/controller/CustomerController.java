package com.banking.customer.controller;

import com.banking.common.dto.ApiResponse;
import com.banking.customer.dto.CustomerCreateRequest;
import com.banking.customer.dto.CustomerResponse;
import com.banking.customer.dto.CustomerUpdateRequest;
import com.banking.customer.service.CreditScoreService;
import com.banking.customer.service.CustomerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/customers")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;
    private final CreditScoreService creditScoreService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<CustomerResponse>>> listCustomers() {
        // TODO: migrate from CustomerResource.getCustomers() — JAX-RS → Spring MVC
        List<CustomerResponse> customers = customerService.listCustomers();
        return ResponseEntity.ok(ApiResponse.success(customers, "Customers listed (placeholder)"));
    }

    @GetMapping("/{sortcode}/{number}")
    public ResponseEntity<ApiResponse<CustomerResponse>> getCustomer(
            @PathVariable String sortcode, @PathVariable String number) {
        // TODO: migrate from COBOL INQCUST — customer inquiry logic
        CustomerResponse customer = customerService.getCustomer(sortcode, number);
        return ResponseEntity.ok(ApiResponse.success(customer));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<CustomerResponse>> createCustomer(
            @Valid @RequestBody CustomerCreateRequest request) {
        // TODO: migrate from COBOL CRECUST — create customer logic
        CustomerResponse customer = customerService.createCustomer(request);
        return ResponseEntity.ok(ApiResponse.success(customer, "Customer created (placeholder)"));
    }

    @PutMapping("/{sortcode}/{number}")
    public ResponseEntity<ApiResponse<CustomerResponse>> updateCustomer(
            @PathVariable String sortcode,
            @PathVariable String number,
            @Valid @RequestBody CustomerUpdateRequest request) {
        // TODO: migrate from COBOL UPDCUST — update customer logic
        CustomerResponse customer = customerService.updateCustomer(sortcode, number, request);
        return ResponseEntity.ok(ApiResponse.success(customer, "Customer updated (placeholder)"));
    }

    @DeleteMapping("/{sortcode}/{number}")
    public ResponseEntity<ApiResponse<Void>> deleteCustomer(
            @PathVariable String sortcode, @PathVariable String number) {
        // TODO: migrate from COBOL DELCUS — delete customer logic
        customerService.deleteCustomer(sortcode, number);
        return ResponseEntity.ok(ApiResponse.success(null, "Customer deleted (placeholder)"));
    }

    @PostMapping("/{sortcode}/{number}/credit-score")
    public ResponseEntity<ApiResponse<CustomerResponse>> calculateCreditScore(
            @PathVariable String sortcode, @PathVariable String number) {
        // TODO: migrate from COBOL CRDTAGY1-5 — credit score calculation
        CustomerResponse customer = creditScoreService.calculateCreditScore(sortcode, number);
        return ResponseEntity.ok(ApiResponse.success(customer, "Credit score calculated (placeholder)"));
    }
}
