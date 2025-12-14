package com.example.ECommerceProject2.Controller;

import com.example.ECommerceProject2.Model.User;
import com.example.ECommerceProject2.Service.userService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class userController {

    @Autowired
    private userService userservice;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @DeleteMapping("/delete")
    public ResponseEntity<?> deleteUser()
    {
        Authentication authentication=SecurityContextHolder.getContext().getAuthentication();
        String username=authentication.getName();
        User user=userservice.findbyusername(username);
        if(user!=null) {
            userservice.deleteUser(user);
            return new ResponseEntity<>("profile has been deleted",HttpStatus.CREATED);
        }
        else {
            return new ResponseEntity<>("not found",HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping("/update")
    public ResponseEntity<?> update(@RequestBody User user )
    {
        Authentication authentication= SecurityContextHolder.getContext().getAuthentication();
        String username=authentication.getName();
       User olduser= userservice.findbyusername(username);
       if(olduser!=null)
       {
           olduser.setUsername(user.getUsername());
           olduser.setPassword(passwordEncoder.encode(user.getPassword()));
           userservice.saveUser(olduser);
       }
       return new ResponseEntity<>("profile has been updated",HttpStatus.CREATED);
    }
}
