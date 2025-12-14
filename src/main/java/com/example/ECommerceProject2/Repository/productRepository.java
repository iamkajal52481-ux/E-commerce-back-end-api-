package com.example.ECommerceProject2.Repository;

import com.example.ECommerceProject2.Model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface productRepository extends JpaRepository<Product, Integer> {
}
