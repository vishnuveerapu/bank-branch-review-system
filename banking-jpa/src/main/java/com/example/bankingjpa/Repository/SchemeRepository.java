package com.example.bankingjpa.Repository;

import com.example.bankingjpa.Model.Scheme;
import org.springframework.boot.json.JacksonJsonParser;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SchemeRepository extends JpaRepository<Scheme, Integer> {
    List<Scheme> findByBank_BankCode(String bankCode);
    List<Scheme> findByCategory_Id(int categoryId);
}
