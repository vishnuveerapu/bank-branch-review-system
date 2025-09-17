package com.example.bankingjpa.web;

import com.example.bankingjpa.Service.ReviewService;
import com.example.bankingjpa.Model.Customer;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.List;

@RestController
@RequestMapping(path = "/branch/{branchId}/review")
public class ReviewController {
    private ReviewService reviewService;

    @Autowired
    public ReviewController(ReviewService reviewService) {
        this.reviewService = reviewService;
    }
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void createNewReview(@PathVariable(value = "branchId") int branchid,@RequestBody @Valid ReviewDto reviewDto) {
        reviewService.createReview(branchid, reviewDto.getCustomer(), reviewDto.getRating(), reviewDto.getFeedback());
    }

    @GetMapping
    public List<ReviewDto> getAllReviews(@PathVariable(value = "branchId") int branchid) {
        return reviewService.lookupByBranchRatings(branchid)
                .stream()
                .map(ReviewDto::new)
                .collect(Collectors.toList());
    }

    @GetMapping("/average")
    public Map<String, Double> getAverageRating(@PathVariable(value = "branchId") int branchid) {
        return Map.of("average", reviewService.getAverageRating(branchid));
    }

    @PutMapping
    public ReviewDto updateReview(@PathVariable(value = "branchId") int branchid, @RequestBody @Valid ReviewDto reviewDto) {
        return new ReviewDto(reviewService.update(reviewDto.getCustomer(), branchid, reviewDto.getRating(), reviewDto.getFeedback()));
    }

    @PatchMapping
    public ReviewDto updateReviewPartially(@PathVariable(value = "branchId") int branchid, @RequestBody @Valid ReviewDto reviewDto) {
        return new ReviewDto(reviewService.updateSome(reviewDto.getCustomer(), branchid, Optional.ofNullable(reviewDto.getRating()),
                Optional.ofNullable(reviewDto.getFeedback())));
    }

    @DeleteMapping("/{customerId}")
    public void deleteReview(@PathVariable(value = "branchId") int branchid, @PathVariable(value = "customerId") int customerId) {
        reviewService.delete(customerId, branchid);
    }

    @ExceptionHandler(NoSuchElementException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String return404(NoSuchElementException e) {
        return e.getMessage();
    }

}
