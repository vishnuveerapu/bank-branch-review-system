package com.example.bankingjpa.Model;


import jakarta.persistence.*;
import lombok.*;

@Table(name = "category")
@Entity
@AllArgsConstructor

@Getter
public class Category {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column
    private String name;

    public Category(String name){
        this.name = name;
    }
    protected Category(){}

    @Override
    public String toString(){
        return "Category{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o){
        if (this == o) return true;
        if(o == null || getClass() != o.getClass()) return false;
        Category that = (Category) o;
        return id == that.id && name.equals(that.name);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
