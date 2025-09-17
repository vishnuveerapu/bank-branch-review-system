package com.example.bankingjpa.Repository;

import com.example.bankingjpa.Model.Bank;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface BankRepository extends JpaRepository<Bank, String> {
    Optional<Bank> findByName(String name);
}
