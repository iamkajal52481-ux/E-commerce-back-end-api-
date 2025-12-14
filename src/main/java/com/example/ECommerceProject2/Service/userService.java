package com.example.ECommerceProject2.Service;

import com.example.ECommerceProject2.Model.User;
import com.example.ECommerceProject2.Repository.userRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class userService {
    @Autowired
    private userRepository userrepository;
    //private  static final PasswordEncoder passwordEncoder=new BCryptPasswordEncoder();
    public List<User> getall()
    {
       return userrepository.findAll();
    }
    public void saveUser(User user)
    {
        userrepository.save(user);
    }
    public void deleteUser(User user)
    {
userrepository.delete(user);
    }

    public User findbyusername(String username)
    {
        return userrepository.findByUsername(username);
    }


    public void saveadmin(User user) {
        userrepository.save(user);

    }
}
