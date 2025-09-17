package com.example.bankingjpa.Model;

import jakarta.persistence.*;
import lombok.*;

import java.util.Objects;

@Table(name = "schemes")
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
public class Scheme {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column
    private String name;

    @Column
    private String description;

    @ManyToOne
    @JoinColumn(name = "bank_code", referencedColumnName = "bankCode")
    private Bank bank;

    @ManyToOne
    @JoinColumn(name = "category_id",referencedColumnName = "id")
    private Category category;

    @Column
    private double interestRate;
    protected Scheme() {
    }
    public Scheme(String name, String description, Bank bank, Category category, double interestRate){
        this.name = name;
        this.description = description;
        this.bank = bank;
        this.category = category;
        this.interestRate = interestRate;
    }

    @Override
    public String toString(){
        return "Schemes{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", interestRate='" + interestRate + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o){
        if (this == o) return true;
        if(o == null || getClass() != o.getClass()) return false;
        Scheme that = (Scheme) o;
        return id == that.id && name.equals(that.name) && description.equals(that.description) && interestRate == that.interestRate;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, description, interestRate);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public Bank getBank() {
        return bank;
    }

    public Category getCategory() {
        return category;
    }

    public double getInterestRate() {
        return interestRate;
    }
}
