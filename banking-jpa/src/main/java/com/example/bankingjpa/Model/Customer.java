package com.example.bankingjpa.Model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import java.util.Objects;

@Table(name = "customers")
@Entity
@AllArgsConstructor
@Getter
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column
    private String name;

    @Column
    private int age;

    @Column
    private String gender;

    @Column(unique = true)
    private String email;

    @Column
    private Long income;

    @Column
    private int credit_score;

    @Column(unique = true, nullable = false)
    private Long phone;

    @Column
    private String address;

    public int getId() {
        return id;
    }
    protected Customer() {
    }
    public Customer(String name, int age, String gender, String email, Long income, int credit_score,
                    Long phone, String address){
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.email = email;
        this.income = income;
        this.credit_score = credit_score;
        this.phone = phone;
        this.address = address;
    }

    @Override
    public String toString(){
        return "Customer details{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", age='" + age + '\'' +
                ", gender=" + gender + '\'' +
                ", email='" + email + '\'' +
                ", income='" + income + '\'' +
                ", credit_score='" + credit_score + '\'' +
                ", phone='" + phone + '\'' +
                ", address='" + address + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o){
        if (this == o) return true;
        if(o == null || getClass() != o.getClass()) return false;
        Customer that = (Customer) o;
        return Objects.equals(id,that.id) &&
                Objects.equals(name,that.name) &&
                Objects.equals(age,that.age) &&
                Objects.equals(gender,that.gender) &&
                Objects.equals(email,that.email) &&
                Objects.equals(income,that.income) &&
                Objects.equals(credit_score,that.credit_score) &&
                Objects.equals(phone,that.phone) &&
                Objects.equals(address,that.address);


    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getGender() {
        return gender;
    }

    public String getEmail() {
        return email;
    }

    public Long getIncome() {
        return income;
    }

    public int getCredit_score() {
        return credit_score;
    }

    public Long getPhone() {
        return phone;
    }

    public String getAddress() {
        return address;
    }
}
