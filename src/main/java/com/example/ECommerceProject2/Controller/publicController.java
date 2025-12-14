package com.example.ECommerceProject2.Controller;

import com.example.ECommerceProject2.DTO.authResponse;
import com.example.ECommerceProject2.DTO.loginRequest;
import com.example.ECommerceProject2.DTO.registrationRequest;
import com.example.ECommerceProject2.Model.Product;
import com.example.ECommerceProject2.Model.Role;
import com.example.ECommerceProject2.Model.User;
import com.example.ECommerceProject2.Repository.userRepository;
import com.example.ECommerceProject2.Service.CustomUserDetailsService;
import com.example.ECommerceProject2.Service.jwtService;
import com.example.ECommerceProject2.Service.productService;
import com.example.ECommerceProject2.Service.userService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;
@RestController
@RequestMapping("/public")
public class publicController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private userService userservice;
    @Autowired
    private userRepository userRepository;

    @Autowired
    private jwtService jwtService;
    @Autowired
    private productService productservice;
    @Autowired
    private CustomUserDetailsService customUserDetailsService;

    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private com.example.ECommerceProject2.Repository.roleRepository roleRepository;

    @GetMapping("/get")
    public List<Product> getAllProducts() {
        return productservice.getAllProducts();
    }

    @PostMapping("/signup")
    public ResponseEntity<?> registerUser(@RequestBody registrationRequest signUpRequest) {

        // 1. Check if username already exists
        if (userRepository.existsByUsername(signUpRequest.getUsername())) {
            return new ResponseEntity<>("Error: Username is already taken!", HttpStatus.BAD_REQUEST);
        }

        // 2. Create new user's account
        User user = new User();
        user.setUsername(signUpRequest.getUsername());

        // 3. Hash the password before saving
        user.setPassword(passwordEncoder.encode(signUpRequest.getPassword()));

        // 4. Assign default role (ROLE_USER)
        Role userRole = roleRepository.findByName(Role.RoleName.ROLE_USER)
                .orElseThrow(() -> new RuntimeException("Error: Role not found. Please initialize roles in DB."));

        user.setRoles(Collections.singleton(userRole));

        // 5. Save the user to the database
        userservice.saveUser(user);

        return new ResponseEntity<>("User registered successfully!", HttpStatus.OK);
    }

    @PostMapping("/login")
    public ResponseEntity<authResponse> authenticateAndGetToken(@RequestBody loginRequest authRequest) {

        // Step 1: Attempt to authenticate the user using Spring Security's AuthenticationManager
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(authRequest.getUsername(), authRequest.getPassword())
        );

        if (authentication.isAuthenticated()) {

            // Step 2: If authentication succeeds, load the UserDetails (including roles)
            UserDetails userDetails = customUserDetailsService.loadUserByUsername(authRequest.getUsername());

            // Step 3: Generate the token, embedding the roles in the claims
            String token = jwtService.generateToken(userDetails);

            // Step 4: Return the token to the client
            return ResponseEntity.ok(new authResponse(token));

        } else {
            // This part is generally handled by Spring Security exceptions,
            // but a custom exception handler would manage the response detail.
            throw new RuntimeException("Invalid username or password.");
        }
    }
}
