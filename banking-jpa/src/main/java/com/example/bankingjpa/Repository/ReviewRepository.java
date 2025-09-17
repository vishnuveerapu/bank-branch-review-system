package com.example.bankingjpa.Repository;

import com.example.bankingjpa.Model.Customer;
import com.example.bankingjpa.Model.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import java.util.List;
import java.util.Optional;

@RepositoryRestResource(exported = false)
public interface ReviewRepository extends JpaRepository<Review, Integer>, CrudRepository<Review, Integer> {
    // Find reviews for a specific branch
    List<Review> findByBranch_Id(int branchId);

    // Find reviews by customer
    List<Review> findByCustomerId(int customerId);

    Optional<Review> findByCustomerIdAndBranch_Id(int customer, int branchId);

    List<Review> findByRating(int rating);
}
