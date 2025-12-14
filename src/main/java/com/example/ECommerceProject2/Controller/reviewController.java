package com.example.ECommerceProject2.Controller;

import com.example.ECommerceProject2.Model.Review;
import com.example.ECommerceProject2.Service.reviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/reviews")
public class reviewController {
    @Autowired
    private reviewService reviewservice;

    @PostMapping("/add")
    public ResponseEntity<?> addreview(@RequestParam int productid, @RequestParam int rating,
                                    @RequestParam  String comment, Authentication auth)
    {
        Review review= reviewservice.addreview(auth.getName(), productid,rating,comment);
   return new ResponseEntity<>("review has been added", HttpStatus.CREATED);
    }

    @GetMapping("/get/{productid}")
    public List<Review> getreview(@PathVariable int productid)
    {
        return reviewservice.getProductReview(productid);
    }

    @GetMapping("/rating/{productid}")
    public double getReviewRating(@PathVariable int productid)
    {
        return reviewservice.getreviewrating(productid);
    }
}

