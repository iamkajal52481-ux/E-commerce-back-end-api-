package com.example.ECommerceProject2.Service;

import com.example.ECommerceProject2.Model.Role;
import com.example.ECommerceProject2.Model.User;
import com.example.ECommerceProject2.Repository.userRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collection;
import java.util.stream.Collectors;
@Service
public class CustomUserDetailsService implements UserDetailsService {



    @Autowired
    private userRepository userRepository;

    @Override
    @Transactional // Ensures the entity and its lazy-loaded roles are accessible
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

      // Fetch the user entity from the database
      User user=userRepository.findByUsername(username);
      if(user==null)
      {
        throw new RuntimeException("not found");
      }
      // Convert the database User entity into a Spring Security UserDetails object
      return new org.springframework.security.core.userdetails.User(
              user.getUsername(),
              user.getPassword(),
              mapRolesToAuthorities(user.getRoles()) // Crucial step: map roles to authorities
      );
    }

    // Helper method to convert the Role entities into GrantedAuthorities
    private Collection<? extends GrantedAuthority> mapRolesToAuthorities(Collection<Role> roles) {
      return roles.stream()
              .map(role -> new SimpleGrantedAuthority(role.getName().name()))
              .collect(Collectors.toList());
    }
  }
  /*
@Autowired
private userRepository userrepository;
  @Override
  public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
    User user=userrepository.findByUsername(username);
    if(user==null)
    {
      throw new RuntimeException("not found");
    }
    return org.springframework.security.core.userdetails
            .User.builder()
            .username(user.getUsername())
            .password(user.getPassword())
            .roles(user.getRoles().toArray(new String[0]))
            .build();
  }
}

   */
