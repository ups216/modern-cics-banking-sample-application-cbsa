package com.banking.account.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "bank_account", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"sortcode", "account_number"})
})
@Data
@NoArgsConstructor
@AllArgsConstructor
public class BankAccount {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 6)
    private String sortcode;

    @Column(nullable = false, length = 8, name = "account_number")
    private String accountNumber;

    @Column(nullable = false, length = 10, name = "customer_number")
    private String customerNumber;

    @Column(nullable = false, length = 8, name = "account_type")
    private String accountType;

    @Column(nullable = false, precision = 6, scale = 2, name = "interest_rate")
    private BigDecimal interestRate;

    @Column(nullable = false, name = "opened_date")
    private LocalDate openedDate;

    @Column(nullable = false, precision = 12, scale = 2, name = "overdraft_limit")
    private BigDecimal overdraftLimit;

    @Column(name = "last_stmt_date")
    private LocalDate lastStmtDate;

    @Column(name = "next_stmt_date")
    private LocalDate nextStmtDate;

    @Column(nullable = false, precision = 12, scale = 2, name = "available_balance")
    private BigDecimal availableBalance;

    @Column(nullable = false, precision = 12, scale = 2, name = "actual_balance")
    private BigDecimal actualBalance;
}
