package com.banking.transaction.service;

import com.banking.common.exception.BusinessException;
import com.banking.transaction.dto.DebitCreditRequest;
import com.banking.transaction.dto.TransactionResponse;
import com.banking.transaction.dto.TransferRequest;
import com.banking.transaction.exception.TransactionException;
import com.banking.transaction.model.BankProctran;
import com.banking.transaction.repository.ProctranRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TransactionService {

    private final ProctranRepository proctranRepository;

    public List<TransactionResponse> listTransactions() {
        // TODO: migrate from ProcessedTransactionResource — JAX-RS → Spring MVC
        return proctranRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    public TransactionResponse getTransaction(String sortcode, String transactionNumber) {
        // TODO: migrate from COBOL PROCTRAN query — transaction inquiry logic
        BankProctran proctran = proctranRepository.findBySortcodeAndTransactionNumber(sortcode, transactionNumber)
                .orElseThrow(() -> new TransactionException("TRANSACTION_NOT_FOUND",
                        "Transaction not found: " + sortcode + "/" + transactionNumber));
        return toResponse(proctran);
    }

    @Transactional
    public TransactionResponse debitCredit(DebitCreditRequest request) {
        // TODO: migrate from COBOL DBCRFUN — debit/credit account logic
        BankProctran proctran = new BankProctran();
        proctran.setSortcode(request.getSortcode());
        proctran.setTransactionNumber(generateTransactionNumber());
        proctran.setTransactionDate(LocalDate.now());
        proctran.setTransactionTime(LocalTime.now());
        proctran.setTransactionType(request.getType());
        proctran.setDescription(request.getDescription());
        proctran.setAmount(request.getAmount());
        BankProctran saved = proctranRepository.save(proctran);
        return toResponse(saved);
    }

    @Transactional
    public TransactionResponse transfer(TransferRequest request) {
        // TODO: migrate from COBOL XFRFUN — transfer between accounts logic
        // This is a placeholder — actual transfer requires Saga pattern
        BankProctran proctran = new BankProctran();
        proctran.setSortcode(request.getFromSortcode());
        proctran.setTransactionNumber(generateTransactionNumber());
        proctran.setTransactionDate(LocalDate.now());
        proctran.setTransactionTime(LocalTime.now());
        proctran.setTransactionType("XFR");
        proctran.setDescription(request.getDescription());
        proctran.setAmount(request.getAmount());
        BankProctran saved = proctranRepository.save(proctran);
        return toResponse(saved);
    }

    private String generateTransactionNumber() {
        return String.format("%08d", System.currentTimeMillis() % 100000000);
    }

    private TransactionResponse toResponse(BankProctran proctran) {
        return new TransactionResponse(
                proctran.getId(),
                proctran.getSortcode(),
                proctran.getTransactionNumber(),
                proctran.getTransactionDate(),
                proctran.getTransactionTime(),
                proctran.getReferenceNumber(),
                proctran.getTransactionType(),
                proctran.getDescription(),
                proctran.getAmount()
        );
    }
}
