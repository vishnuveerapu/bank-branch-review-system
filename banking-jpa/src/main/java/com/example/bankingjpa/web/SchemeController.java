package com.example.bankingjpa.web;

import com.example.bankingjpa.Model.Scheme;
import com.example.bankingjpa.Service.SchemeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/schemes")
public class SchemeController {

    @Autowired
    private SchemeService schemeService;

    @PostMapping
    public Scheme createScheme(@RequestBody Scheme scheme) {
        return schemeService.createScheme(
                scheme.getName(),
                scheme.getDescription(),
                scheme.getBank().getBankCode(),
                scheme.getCategory().getId(),
                scheme.getInterestRate()
        );
    }

    @GetMapping
    public List<Scheme> getAllSchemes() {
        return schemeService.lookupAll();
    }

    @GetMapping("/bank/{bankCode}")
    public List<Scheme> getSchemesByBank(@PathVariable String bankCode) {
        return schemeService.lookupByBank(bankCode);
    }

    @GetMapping("/category/{categoryId}")
    public List<Scheme> getSchemesByCategory(@PathVariable int categoryId) {
        return schemeService.lookupByCategory(categoryId);
    }
}
