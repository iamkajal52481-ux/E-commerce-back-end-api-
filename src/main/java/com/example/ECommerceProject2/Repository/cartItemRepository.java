package com.example.ECommerceProject2.Repository;


import com.example.ECommerceProject2.Model.CartItem;
import com.example.ECommerceProject2.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface cartItemRepository extends JpaRepository<CartItem,Integer> {
    List<CartItem> findByUser(User user);

}
