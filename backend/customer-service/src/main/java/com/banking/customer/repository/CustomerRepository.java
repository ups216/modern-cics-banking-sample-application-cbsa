package com.banking.customer.repository;

import com.banking.customer.model.BankCustomer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CustomerRepository extends JpaRepository<BankCustomer, Long> {

    Optional<BankCustomer> findBySortcodeAndCustomerNumber(String sortcode, String customerNumber);

    List<BankCustomer> findByNameContaining(String name);
}
