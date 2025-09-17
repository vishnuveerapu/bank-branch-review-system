package com.example.bankingjpa.Model;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;
import java.util.Objects;

@Table(name = "banks")
@Entity
@Getter
@Setter
public class Bank {

    @Id
    @Column(nullable = false, unique = true, length = 4)
    private String bankCode;


    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String headquarters;
    public Bank(){}

    public Bank(String bankCode, String name, String headquarters) {
        this.bankCode = bankCode;
        this.name = name;
        this.headquarters = headquarters;
    }
    @Override
    public String toString() {
        return "Bank{" +
                "code='" + bankCode + '\'' +
                ", name='" + name + '\'' +
                ", headquarters='" + headquarters + '\'' +
                '}';
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if(o == null || getClass() != o.getClass()) return false;
        Bank that = (Bank) o;
        return bankCode.equals(that.bankCode) &&
                name.equals(that.name) &&
                headquarters.equals(that.headquarters);
    }
    @Override
    public int hashCode() {
        return Objects.hash(bankCode, name);
    }

    public String getBankCode() {
        return bankCode;
    }

    public String getName() {
        return name;
    }

    public String getHeadquarters() {
        return headquarters;
    }
}
