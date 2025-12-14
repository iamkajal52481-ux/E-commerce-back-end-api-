package com.example.ECommerceProject2.Service;

import com.example.ECommerceProject2.Model.Product;
import com.example.ECommerceProject2.Model.Review;
import com.example.ECommerceProject2.Model.User;
import com.example.ECommerceProject2.Repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class reviewService {
    @Autowired
    private userRepository userrepository;

    @Autowired
    private productRepository productrepository;

    @Autowired
    private orderItemRepository orderItemrepository;

    @Autowired
    private cartItemRepository cartitemRepository;

    @Autowired
    private orderRepository orderrepository;

    @Autowired
    private reviewRepository reviewrepository;

    public Review addreview(String username, int productid, int rating, String comment) {
        User user= userrepository.findByUsername(username);
        if(user==null) {
            throw  new RuntimeException(" user not found");
        }

        Product product=productrepository.findById(productid)
                .orElseThrow(()->new RuntimeException("product not found"));

        //check if user bought this product
        boolean purchased=orderItemrepository.findAll().stream()
                .anyMatch(item->item.getProduct().getId()==productid &&
                item.getOrder().getUser().getUsername().equals(username));

        if(!purchased) throw new RuntimeException("just review the product ");

        Review review=new Review();
        review.setUser(user);
        review.setProduct(product);
        review.setRating(rating);
        review.setComment(comment);
      return   reviewrepository.save(review);
    }

    public List<Review> getProductReview(int productid) {
        Product product=productrepository.findById(productid)
                .orElseThrow(()->new RuntimeException("product not found"));
        return reviewrepository.findByProduct(product);
    }

    public double getreviewrating(int productid) {
        List<Review> reviews=getProductReview(productid);
        if(reviews.isEmpty())return  0.0;
        return reviews.stream().mapToInt(Review::getRating).average().orElse(0.0);
    }
}
