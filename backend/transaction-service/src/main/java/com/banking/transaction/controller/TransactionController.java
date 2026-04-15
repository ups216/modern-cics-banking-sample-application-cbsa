package com.banking.transaction.controller;

import com.banking.common.dto.ApiResponse;
import com.banking.transaction.dto.DebitCreditRequest;
import com.banking.transaction.dto.TransactionResponse;
import com.banking.transaction.dto.TransferRequest;
import com.banking.transaction.service.TransactionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<TransactionResponse>>> listTransactions() {
        // TODO: migrate from ProcessedTransactionResource — JAX-RS → Spring MVC
        List<TransactionResponse> transactions = transactionService.listTransactions();
        return ResponseEntity.ok(ApiResponse.success(transactions, "Transactions listed (placeholder)"));
    }

    @GetMapping("/{sortcode}/{number}")
    public ResponseEntity<ApiResponse<TransactionResponse>> getTransaction(
            @PathVariable String sortcode, @PathVariable String number) {
        // TODO: migrate from COBOL PROCTRAN query — transaction inquiry
        TransactionResponse transaction = transactionService.getTransaction(sortcode, number);
        return ResponseEntity.ok(ApiResponse.success(transaction));
    }

    @PostMapping("/debit-credit")
    public ResponseEntity<ApiResponse<TransactionResponse>> debitCredit(
            @Valid @RequestBody DebitCreditRequest request) {
        // TODO: migrate from COBOL DBCRFUN — debit or credit account
        TransactionResponse transaction = transactionService.debitCredit(request);
        return ResponseEntity.ok(ApiResponse.success(transaction, "Debit/credit processed (placeholder)"));
    }

    @PostMapping("/transfer")
    public ResponseEntity<ApiResponse<TransactionResponse>> transfer(
            @Valid @RequestBody TransferRequest request) {
        // TODO: migrate from COBOL XFRFUN — transfer between accounts
        TransactionResponse transaction = transactionService.transfer(request);
        return ResponseEntity.ok(ApiResponse.success(transaction, "Transfer processed (placeholder)"));
    }
}
