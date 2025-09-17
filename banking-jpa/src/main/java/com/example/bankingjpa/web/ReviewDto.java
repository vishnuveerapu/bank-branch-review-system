package com.example.bankingjpa.web;


import com.example.bankingjpa.Model.Review;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;

@Data
@Getter
@Setter
public class ReviewDto {
    @Min(0)
    @Max(5)
    private int rating;
    @Size(max=255)
    private String feedback;
    @NonNull
    private int customer;
    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public String getFeedback() {
        return feedback;
    }
    public int getCustomer() {
        return customer;
    }

    public void setFeedback(String feedback) {
        this.feedback = feedback;
    }
    public ReviewDto(int customer,int rating, String feedback) {
        this.customer = customer;
        this.rating = rating;
        this.feedback = feedback;
    }

    public ReviewDto(Review entity){
        this.customer = entity.getCustomer().getId();
        this.rating = entity.getRating();
        this.feedback = entity.getFeedback();
    }
    public ReviewDto() {
    }
}
