package com.banking.customer.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "bank_customer", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"sortcode", "customer_number"})
})
@Data
@NoArgsConstructor
@AllArgsConstructor
public class BankCustomer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 6)
    private String sortcode;

    @Column(nullable = false, length = 10, name = "customer_number")
    private String customerNumber;

    @Column(nullable = false, length = 60)
    private String name;

    @Column(length = 160)
    private String address;

    @Column(name = "date_of_birth")
    private LocalDate dateOfBirth;

    @Column(name = "credit_score")
    private Integer creditScore;

    @Column(name = "cs_review_date")
    private LocalDate csReviewDate;
}
