package com.banking.account.controller;

import com.banking.account.dto.AccountCreateRequest;
import com.banking.account.dto.AccountResponse;
import com.banking.account.dto.AccountUpdateRequest;
import com.banking.account.service.AccountService;
import com.banking.common.dto.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping("/api/v1/accounts")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<AccountResponse>>> listAccounts() {
        // TODO: migrate from AccountsResource.getAccounts() — JAX-RS → Spring MVC
        List<AccountResponse> accounts = accountService.listAccounts();
        return ResponseEntity.ok(ApiResponse.success(accounts, "Accounts listed (placeholder)"));
    }

    @GetMapping("/{sortcode}/{number}")
    public ResponseEntity<ApiResponse<AccountResponse>> getAccount(
            @PathVariable String sortcode, @PathVariable String number) {
        // TODO: migrate from COBOL INQACC — account inquiry logic
        AccountResponse account = accountService.getAccount(sortcode, number);
        return ResponseEntity.ok(ApiResponse.success(account));
    }

    @GetMapping("/customer/{customerNumber}")
    public ResponseEntity<ApiResponse<List<AccountResponse>>> getAccountsByCustomer(
            @PathVariable String customerNumber) {
        // TODO: migrate from COBOL INQACCCU — accounts by customer inquiry
        List<AccountResponse> accounts = accountService.getAccountsByCustomer(customerNumber);
        return ResponseEntity.ok(ApiResponse.success(accounts));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<AccountResponse>> createAccount(
            @Valid @RequestBody AccountCreateRequest request) {
        // TODO: migrate from COBOL CREACC — create account logic
        AccountResponse account = accountService.createAccount(request);
        return ResponseEntity.ok(ApiResponse.success(account, "Account created (placeholder)"));
    }

    @PutMapping("/{sortcode}/{number}")
    public ResponseEntity<ApiResponse<AccountResponse>> updateAccount(
            @PathVariable String sortcode,
            @PathVariable String number,
            @Valid @RequestBody AccountUpdateRequest request) {
        // TODO: migrate from COBOL UPDACC — update account logic
        AccountResponse account = accountService.updateAccount(sortcode, number, request);
        return ResponseEntity.ok(ApiResponse.success(account, "Account updated (placeholder)"));
    }

    @DeleteMapping("/{sortcode}/{number}")
    public ResponseEntity<ApiResponse<Void>> deleteAccount(
            @PathVariable String sortcode, @PathVariable String number) {
        // TODO: migrate from COBOL DELACC — delete account logic
        accountService.deleteAccount(sortcode, number);
        return ResponseEntity.ok(ApiResponse.success(null, "Account deleted (placeholder)"));
    }
}
