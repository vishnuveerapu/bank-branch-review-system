package com.example.bankingjpa.web;

import com.example.bankingjpa.Model.Branch;
import com.example.bankingjpa.Service.BranchService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/branches")
public class BranchController {

    @Autowired
    private BranchService branchService;

    @PostMapping
    public Branch createBranch(@RequestBody Branch branch) {
        return branchService.createBranch(
                branch.getIfscCode(),
                branch.getBank().getBankCode(),
                branch.getBranchName(),
                branch.getAddress(),
                branch.getCity(),
                branch.getDistrict(),
                branch.getState(),
                branch.getPhone()
        );
    }

    @GetMapping
    public List<Branch> getAllBranches() {
        return branchService.lookupAll();
    }

    @GetMapping("/{ifscCode}")
    public Optional<Branch> getBranchByIfsc(@PathVariable String ifscCode) {
        return branchService.findBranchByIfsc(ifscCode);
    }

    @GetMapping("/bank/{bankCode}")
    public List<Branch> getBranchesByBankCode(@PathVariable String bankCode) {
        return branchService.findByBankCode(bankCode);
    }
}
