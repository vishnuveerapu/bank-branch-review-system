package com.example.bankingjpa.Repository;

import com.example.bankingjpa.Model.Bank;
import com.example.bankingjpa.Model.Branch;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BranchRepository extends JpaRepository<Branch, Integer> {
    List<Branch> findByBank_BankCode(String bankCode);
    Optional<Branch> findByIfscCode(String ifscCode);
}
