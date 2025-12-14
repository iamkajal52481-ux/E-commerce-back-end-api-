package com.example.ECommerceProject2.Repository;

import com.example.ECommerceProject2.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface userRepository extends JpaRepository<User,Integer> {

    User findByUsername(String username);
    Boolean existsByUsername(String username);
}
