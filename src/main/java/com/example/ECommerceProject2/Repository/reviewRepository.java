package com.example.ECommerceProject2.Repository;

import com.example.ECommerceProject2.Model.Product;
import com.example.ECommerceProject2.Model.Review;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface reviewRepository extends JpaRepository<Review,Integer> {
    List<Review> findByProduct(Product product);
}
