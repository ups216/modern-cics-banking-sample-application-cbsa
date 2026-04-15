package com.banking.transaction.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "bank_proctran", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"sortcode", "transaction_number"})
})
@Data
@NoArgsConstructor
@AllArgsConstructor
public class BankProctran {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 6)
    private String sortcode;

    @Column(nullable = false, length = 8, name = "transaction_number")
    private String transactionNumber;

    @Column(nullable = false, name = "transaction_date")
    private LocalDate transactionDate;

    @Column(nullable = false, name = "transaction_time")
    private LocalTime transactionTime;

    @Column(length = 12, name = "reference_number")
    private String referenceNumber;

    @Column(nullable = false, length = 3, name = "transaction_type")
    private String transactionType;

    @Column(length = 40)
    private String description;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal amount;
}
