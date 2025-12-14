package com.example.ECommerceProject2.Repository;

import com.example.ECommerceProject2.Model.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface orderItemRepository extends JpaRepository<OrderItem,Integer> {
}
