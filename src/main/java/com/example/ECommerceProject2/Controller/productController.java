package com.example.ECommerceProject2.Controller;

import com.example.ECommerceProject2.Model.Product;
import com.example.ECommerceProject2.Repository.productRepository;
import com.example.ECommerceProject2.Service.productService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/product")
//@PreAuthorize("hasRole('ADMIN')")
public class productController {
    @Autowired
    private productRepository productrepository;

    @Autowired
    private productService productservice;

    @Autowired
    private productRepository productRepository;
    @GetMapping("/getbyid/{id}")
    public Optional<Product> getById(@PathVariable int id)
    {
        return productRepository.findById(id);
    }

    @PostMapping("/add")
    public ResponseEntity<?> addProducts(@RequestBody Product product) {
        productservice.saveEntry(product);
        return new ResponseEntity<>("Product has been saved",HttpStatus.CREATED);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteProduct(@PathVariable int id) {
        String message=productservice.deleteproduct(id);
        return new ResponseEntity<>(message,HttpStatus.NO_CONTENT);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateProduct(@PathVariable int id, @RequestBody Product newproduct) {
     try
     {
         Product updated =  productservice.updateproduct(id,newproduct);
         return ResponseEntity.ok(updated);
              } catch (RuntimeException e) {
         return  ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
     }
    }


}
