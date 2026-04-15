package com.banking.account.service;

import com.banking.account.dto.AccountCreateRequest;
import com.banking.account.dto.AccountResponse;
import com.banking.account.dto.AccountUpdateRequest;
import com.banking.account.exception.AccountNotFoundException;
import com.banking.account.model.BankAccount;
import com.banking.account.repository.AccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AccountService {

    private final AccountRepository accountRepository;

    public List<AccountResponse> listAccounts() {
        // TODO: migrate from AccountsResource.getAccounts() — JAX-RS → Spring MVC
        return accountRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    public AccountResponse getAccount(String sortcode, String accountNumber) {
        // TODO: migrate from COBOL INQACC — account inquiry logic
        BankAccount account = accountRepository.findBySortcodeAndAccountNumber(sortcode, accountNumber)
                .orElseThrow(() -> new AccountNotFoundException(sortcode, accountNumber));
        return toResponse(account);
    }

    public List<AccountResponse> getAccountsByCustomer(String customerNumber) {
        // TODO: migrate from COBOL INQACCCU — accounts by customer inquiry
        return accountRepository.findByCustomerNumber(customerNumber).stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional
    public AccountResponse createAccount(AccountCreateRequest request) {
        // TODO: migrate from COBOL CREACC — create account logic
        BankAccount account = new BankAccount();
        account.setSortcode(request.getSortcode());
        account.setAccountNumber(request.getAccountNumber());
        account.setCustomerNumber(request.getCustomerNumber());
        account.setAccountType(request.getAccountType());
        account.setInterestRate(request.getInterestRate() != null ? request.getInterestRate() : BigDecimal.ZERO);
        account.setOpenedDate(LocalDate.now());
        account.setOverdraftLimit(request.getOverdraftLimit() != null ? request.getOverdraftLimit() : BigDecimal.ZERO);
        account.setAvailableBalance(BigDecimal.ZERO);
        account.setActualBalance(BigDecimal.ZERO);
        BankAccount saved = accountRepository.save(account);
        return toResponse(saved);
    }

    @Transactional
    public AccountResponse updateAccount(String sortcode, String accountNumber, AccountUpdateRequest request) {
        // TODO: migrate from COBOL UPDACC — update account logic
        BankAccount account = accountRepository.findBySortcodeAndAccountNumber(sortcode, accountNumber)
                .orElseThrow(() -> new AccountNotFoundException(sortcode, accountNumber));
        if (request.getCustomerNumber() != null) {
            account.setCustomerNumber(request.getCustomerNumber());
        }
        if (request.getAccountType() != null) {
            account.setAccountType(request.getAccountType());
        }
        if (request.getInterestRate() != null) {
            account.setInterestRate(request.getInterestRate());
        }
        if (request.getOverdraftLimit() != null) {
            account.setOverdraftLimit(request.getOverdraftLimit());
        }
        if (request.getAvailableBalance() != null) {
            account.setAvailableBalance(request.getAvailableBalance());
        }
        if (request.getActualBalance() != null) {
            account.setActualBalance(request.getActualBalance());
        }
        BankAccount saved = accountRepository.save(account);
        return toResponse(saved);
    }

    @Transactional
    public void deleteAccount(String sortcode, String accountNumber) {
        // TODO: migrate from COBOL DELACC — delete account logic
        BankAccount account = accountRepository.findBySortcodeAndAccountNumber(sortcode, accountNumber)
                .orElseThrow(() -> new AccountNotFoundException(sortcode, accountNumber));
        accountRepository.delete(account);
    }

    private AccountResponse toResponse(BankAccount account) {
        return new AccountResponse(
                account.getId(),
                account.getSortcode(),
                account.getAccountNumber(),
                account.getCustomerNumber(),
                account.getAccountType(),
                account.getInterestRate(),
                account.getOpenedDate(),
                account.getOverdraftLimit(),
                account.getLastStmtDate(),
                account.getNextStmtDate(),
                account.getAvailableBalance(),
                account.getActualBalance()
        );
    }
}
