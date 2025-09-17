package com.example.bankingjpa.web;

import com.example.bankingjpa.Model.Bank;
import com.example.bankingjpa.Service.BankService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/banks")
public class BankController {

    @Autowired
    private BankService bankService;

    @PostMapping
    public Bank createBank(@RequestBody Bank bank) {
        return bankService.createBank(bank.getBankCode(), bank.getName(), bank.getHeadquarters());
    }

    @GetMapping
    public List<Bank> getAllBanks() {
        return bankService.lookupAll();
    }

    @GetMapping("/{code}")
    public Optional<Bank> getBankByCode(@PathVariable String code) {
        return bankService.getBankByCode(code);
    }
}
