package com.example.bankingjpa.Model;

import jakarta.persistence.*;
import lombok.*;


@Table(name = "reviews")
@Entity
@Data
@Getter
@Setter
@AllArgsConstructor
public class Review {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(length = 255)
    private String feedback;

    @Column(nullable = false)
    private int rating; // Rating out of 5

    @ManyToOne
    @JoinColumn(name = "customer_id", referencedColumnName ="id",nullable = false) // Review by a customer
    private Customer customer;

    @ManyToOne
    @JoinColumn(name = "branch_id", referencedColumnName = "id",nullable = false) // Review for a branch
    private Branch branch;


    public String getFeedback() {
        return feedback;
    }
    public void setFeedback(String feedback) {
        this.feedback = feedback;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public Customer getCustomer() {
        return customer;
    }


    protected Review(){}
    public Review(Branch branch,Customer customer, int rating, String feedback){
        this.feedback = feedback;
        this.rating = rating;
        this.customer= customer;
        this.branch = branch;
    }

    @Override
    public String toString(){
        return "Review{" +
                "id='" + id + '\'' +
                ", feedback='" + feedback + '\'' +
                ", rating='" + rating + '\'' +
                '}';
    }


    @Override
    public boolean equals(Object o){
        if (this == o) return true;
        if(o == null || getClass() != o.getClass()) return false;
        Review that = (Review) o;
        return id == that.id && feedback.equals(that.feedback) && rating == that.rating;
    }
}