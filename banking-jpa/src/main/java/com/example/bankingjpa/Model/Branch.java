package com.example.bankingjpa.Model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Objects;

@Table(name = "branches")
@Entity
@AllArgsConstructor
@Getter
public class Branch {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false, unique = true, length = 6)
    private String ifscCode;

    @Column
    private String branchName;

    @Column
    private String address;

    @Column
    private String city;

    @Column
    private String district;

    @Column
    private String state;

    @Column
    private Long phone;

    @ManyToOne
    @JoinColumn(name = "bank_code",nullable = false)
    private Bank bank;
    protected Branch() {
    }

    public Branch(String ifscCode, Bank bank,String branchName, String address, String city, String district, String state, Long phone) {
        this.ifscCode = ifscCode;
        this.bank = bank;
        this.branchName = branchName;
        this.address = address;
        this.city = city;
        this.district = district;
        this.state = state;
        this.phone = phone;
    }

    @Override
    public String toString() {
        return "Branch{" +
                "ifsc='" + ifscCode + '\'' +
                ", bankCode='" + bank + '\'' +
                ", branch='" + branchName + '\'' +
                ", address='" + address + '\'' +
                ", city='" + city + '\'' +
                ", district='" + district + '\'' +
                ", state='" + state + '\'' +
                ", phone=" + phone +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if(o == null || getClass() != o.getClass()) return false;
        Branch that = (Branch) o;
        return ifscCode.equals(that.ifscCode) &&
                bank.equals(that.bank) &&
                branchName.equals(that.branchName) &&
                address.equals(that.address) &&
                city.equals(that.city) &&
                district.equals(that.district) &&
                state.equals(that.state) &&
                phone.equals(that.phone);
    }

    public int hashCode() {
        return Objects.hash(ifscCode, bank, branchName, address, city, district, state, phone);
    }

    public String getIfscCode() {
        return ifscCode;
    }

    public String getBranchName() {
        return branchName;
    }

    public String getAddress() {
        return address;
    }

    public String getCity() {
        return city;
    }

    public String getDistrict() {
        return district;
    }

    public String getState() {
        return state;
    }

    public Long getPhone() {
        return phone;
    }

    public Bank getBank() {
        return bank;
    }
}
