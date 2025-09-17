package com.example.bankingjpa.Service;

import com.example.bankingjpa.Model.Branch;
import com.example.bankingjpa.Model.Customer;
import com.example.bankingjpa.Model.Review;
import com.example.bankingjpa.Repository.BranchRepository;
import com.example.bankingjpa.Repository.CustomerRepository;
import com.example.bankingjpa.Repository.ReviewRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

@Service
public class ReviewService {

    private final ReviewRepository reviewRepository;
    private final CustomerRepository customerRepository;
    private final BranchRepository branchRepository;

    @Autowired
    public ReviewService(ReviewRepository reviewRepository,
                         CustomerRepository customerRepository,
                         BranchRepository branchRepository) {
        this.reviewRepository = reviewRepository;
        this.customerRepository = customerRepository;
        this.branchRepository = branchRepository;
    }

    public Review createReview(int branchId, int customerId, int rating, String feedback) {
        Branch branch = verifyBranch(branchId);
        Customer customer = verifyCustomerById(customerId);
        return reviewRepository.save(new Review(branch, customer, rating, feedback));
    }

    public Review update(int customerId, int branchId, int rating, String feedback) {
        Review review = verifyBranchRating(branchId, customerId);
        review.setFeedback(feedback);
        review.setRating(rating);
        return reviewRepository.save(review);
    }

    public Review updateSome(int customerId, int branchId, Optional<Integer> rating, Optional<String> feedback) {
        Review review = verifyBranchRating(branchId, customerId);
        rating.ifPresent(review::setRating);
        feedback.ifPresent(review::setFeedback);
        return reviewRepository.save(review);
    }

    public void delete(int customerId, int branchId) {
        Customer customer = verifyCustomerById(customerId);
        Review review = verifyBranchRating(branchId, customer.getId());
        reviewRepository.delete(review);
    }

    public Double getAverageRating(int branchId) {
        return reviewRepository.findByBranch_Id(branchId)
                .stream()
                .mapToInt(Review::getRating)
                .average()
                .orElse(0.0);
    }

    public Optional<Review> lookupById(int id) {
        return reviewRepository.findById(id);
    }

    public long total() {
        return reviewRepository.count();
    }

    public List<Review> lookupAll() {
        return reviewRepository.findAll();
    }

    public List<Review> lookupByBranchRatings(int branchId) {
        return reviewRepository.findByBranch_Id(branchId);
    }

    public List<Review> lookupByCustomer(int customerId) {
        return reviewRepository.findByCustomerId(customerId);
    }

    public List<Review> lookupByRating(int rating) {
        return reviewRepository.findByRating(rating);
    }

    // ---------- Verification methods ----------

    public Branch verifyBranch(int branchId) {
        return branchRepository.findById(branchId)
                .orElseThrow(() -> new NoSuchElementException("Branch with id " + branchId + " not found"));
    }

    public Customer verifyCustomerById(int customerId) {
        return customerRepository.findById(customerId)
                .orElseThrow(() -> new NoSuchElementException("Customer with id " + customerId + " not found"));
    }

    public Review verifyBranchRating(int branchId, int customerId) {
        return reviewRepository.findByCustomerIdAndBranch_Id(customerId, branchId)
                .orElseThrow(() -> new NoSuchElementException("Review not found for customer " + customerId + " at branch " + branchId));
    }
}
