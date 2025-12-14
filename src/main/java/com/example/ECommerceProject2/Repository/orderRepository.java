package com.example.ECommerceProject2.Repository;

import com.example.ECommerceProject2.Model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface orderRepository extends JpaRepository<Order,Integer> {

    //find all orders placed by a specific user
//List<Order> findByUserUsername(String username);
List<Order> findByUserId(int id);
//find all orders by status(useful for admin)
    List<Order> findByStatus(String status);
}
