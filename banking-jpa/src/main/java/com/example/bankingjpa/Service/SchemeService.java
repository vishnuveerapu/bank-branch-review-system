package com.example.bankingjpa.Service;

import com.example.bankingjpa.Model.Bank;
import com.example.bankingjpa.Model.Category;
import com.example.bankingjpa.Model.Scheme;
import com.example.bankingjpa.Repository.BankRepository;
import com.example.bankingjpa.Repository.CategoryRepository;
import com.example.bankingjpa.Repository.SchemeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SchemeService {
    private final BankRepository bankRepository;
    private final CategoryRepository categoryRepository;
    private final SchemeRepository schemeRepository;

    @Autowired
    public SchemeService(BankRepository bankRepository, CategoryRepository categoryRepository, SchemeRepository schemeRepository) {
        this.categoryRepository = categoryRepository;
        this.schemeRepository = schemeRepository;
        this.bankRepository = bankRepository;
    }

    public Scheme createScheme(String name, String description, String bankCode, int categoryId, double interestRate) {
        Bank bank = bankRepository.findById(bankCode)
                .orElseThrow(() -> new RuntimeException("Bank not found: " + bankCode));

        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new RuntimeException("Category not found: " + categoryId));

        return schemeRepository.save(new Scheme(name, description, bank, category, interestRate));
    }

    public long total() {
        return schemeRepository.count();
    }

    public List<Scheme> lookupAll() {
        return schemeRepository.findAll();
    }

    public List<Scheme> lookupByBank(String bankCode) {
        return schemeRepository.findByBank_BankCode(bankCode);
    }

    public List<Scheme> lookupByCategory(int categoryId) {
        return schemeRepository.findByCategory_Id(categoryId);
    }
}
