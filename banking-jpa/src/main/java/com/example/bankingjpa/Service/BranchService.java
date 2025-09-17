package com.example.bankingjpa.Service;

import com.example.bankingjpa.Model.Bank;
import com.example.bankingjpa.Model.Branch;
import com.example.bankingjpa.Repository.BankRepository;
import com.example.bankingjpa.Repository.BranchRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BranchService {

    private final BranchRepository branchRepository;
    private final BankRepository bankRepository;

    @Autowired
    public BranchService(BankRepository bankRepository, BranchRepository branchRepository) {
        this.bankRepository = bankRepository;
        this.branchRepository = branchRepository;
    }

    public Branch createBranch(String ifscCode, String bankCode, String branchName, String address, String city,
                               String district, String state, Long phone) {
        Bank bank = bankRepository.findById(bankCode)
                .orElseThrow(() -> new RuntimeException("Bank not found: " + bankCode));
        return branchRepository.save(new Branch(ifscCode, bank, branchName, address, city, district, state, phone));
    }

    public List<Branch> findByBankCode(String bankCode) {
        return branchRepository.findByBank_BankCode(bankCode);
    }

    public Optional<Branch> findBranchByIfsc(String ifscCode) {
        return branchRepository.findByIfscCode(ifscCode);
    }

    public List<Branch> lookupAll() {
        return branchRepository.findAll();
    }

    public long total() {
        return branchRepository.count();
    }
}
