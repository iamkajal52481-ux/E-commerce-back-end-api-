package com.example.ECommerceProject2.Security;

    import com.example.ECommerceProject2.Model.Role;
    import com.example.ECommerceProject2.Model.User;
    import com.example.ECommerceProject2.Repository.roleRepository;
    import com.example.ECommerceProject2.Repository.userRepository;
    import org.springframework.beans.factory.annotation.Autowired;
    import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;



import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

    @Component
    class applicationSeeder implements CommandLineRunner {

@Autowired
private userRepository userRepository;
@Autowired
private roleRepository roleRepository;
@Autowired
 private PasswordEncoder passwordEncoder;
/*
        // Constructor Injection (Spring Boot automatically injects dependencies)
        public applicationSeeder(userRepository userRepository, roleRepository roleRepository, PasswordEncoder passwordEncoder) {
            this.userRepository = userRepository;
            this.roleRepository = roleRepository;
            this.passwordEncoder = passwordEncoder;
        }

 */

        @Override
        public void run(String... args) throws Exception {
            // --- 1. save the role --
            Role userRole = roleRepository.findByName(Role.RoleName.ROLE_USER)
                    .orElseGet(() -> {
                        Role role = new Role();
                        role.setName(Role.RoleName.ROLE_USER);
                        return roleRepository.save(role);
                    });

            Role adminRole = roleRepository.findByName(Role.RoleName.ROLE_ADMIN)
                    .orElseGet(() -> {
                        Role role = new Role();
                        role.setName(Role.RoleName.ROLE_ADMIN);
                        return roleRepository.save(role);
                    });

            // --- 2. save the Admin User if it does not exist
            if (userRepository.findByUsername("gaytri")==null) {
                User adminUser = new User();
                adminUser.setUsername("gaytri");

                // hash the password
                adminUser.setPassword(passwordEncoder.encode("12"));

                // assign the ROLE_ADMIN to admin
                Set<Role> adminRoles = new HashSet<>();
                adminRoles.add(adminRole);

                adminUser.setRoles(adminRoles);
                userRepository.save(adminUser);

                System.out.println(">>> Default Admin User 'gaytri' created!");
            }

            // --- 3.save the Normal User(for example)
            if (userRepository.findByUsername("testuser")==null) {
                User testUser = new User();
                testUser.setUsername("testuser");
                testUser.setPassword(passwordEncoder.encode("testpass"));
                testUser.setRoles(Collections.singleton(userRole));
                userRepository.save(testUser);

                System.out.println(">>> Default Test User 'testuser' created!");
            }
        }

}
