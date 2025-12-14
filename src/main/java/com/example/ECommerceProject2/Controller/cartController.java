package com.example.ECommerceProject2.Controller;

import com.example.ECommerceProject2.Model.CartItem;
import com.example.ECommerceProject2.Service.cartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/cart")
public class cartController {
    @Autowired
    private cartService cartservice;

    @PostMapping("/add")
    public ResponseEntity<?> addtocart(@RequestParam int productid, @RequestParam int quantity,Authentication auth)
    {
        cartservice.addToCart(productid,quantity,auth.getName());
        return new ResponseEntity<>("added successfully",HttpStatus.CREATED);
    }
    @GetMapping("/get")
    public Optional<CartItem> getall()
    {
        Authentication authentication= SecurityContextHolder.getContext().getAuthentication();
        String username=authentication.getName();
        return cartservice.getCartItems(username);
    }

    @PutMapping("/update/{cartid}")
    public ResponseEntity<?> update(@PathVariable int cartid, @RequestParam  int quantity,Authentication auth)
    {
           cartservice.updateQuantity(auth.getName(),cartid,quantity);
           return new ResponseEntity<>("updated successfully",HttpStatus.OK);
    }
    @DeleteMapping("delete/{cartid}")
    public ResponseEntity<?> removeCart(@PathVariable int cartid, Authentication auth)
    {
        cartservice.removeCart(auth.getName(),cartid);
        return new ResponseEntity<>("deleted successfully", HttpStatus.NO_CONTENT);
    }

}
