package com.banking.account.repository;

import com.banking.account.model.BankControl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ControlRepository extends JpaRepository<BankControl, String> {

    Optional<BankControl> findByName(String name);
}
