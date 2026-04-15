package com.banking.transaction.repository;

import com.banking.transaction.model.BankProctran;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProctranRepository extends JpaRepository<BankProctran, Long> {

    Optional<BankProctran> findBySortcodeAndTransactionNumber(String sortcode, String transactionNumber);

    List<BankProctran> findBySortcode(String sortcode);
}
