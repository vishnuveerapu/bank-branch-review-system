package com.example.bankingjpa.Service;

import com.example.bankingjpa.Model.Bank;
import com.example.bankingjpa.Repository.BankRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BankService {
    private BankRepository bankRepository;
    public BankService(BankRepository bankRepository) {
        this.bankRepository = bankRepository;
    }
    public Bank createBank(String bankCode, String name, String headquarters) {
        if(!bankRepository.existsById(bankCode)) {
            return bankRepository.save(new Bank(bankCode, name, headquarters));
        }
        return null;
    }
    public List<Bank> lookupAll() {
        return bankRepository.findAll();
    }

    public Optional<Bank> getBankByCode(String bankCode) {
        return bankRepository.findById(bankCode);
    }
    public long total() {
        return bankRepository.count();
    }

}
