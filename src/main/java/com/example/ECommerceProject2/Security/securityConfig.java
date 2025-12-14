package com.example.ECommerceProject2.Security;

import com.example.ECommerceProject2.Filter.jwtAuthFilter;
import com.example.ECommerceProject2.Service.CustomUserDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class securityConfig {
    
    @Autowired
    private CustomUserDetailsService customUserDetailsService;

    @Autowired
    private jwtAuthFilter jwtFilter;
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception
    {
        return http.authorizeHttpRequests(request->request
                        // 1. PUBLIC ENDPOINTS: Allow access for authentication
                .requestMatchers("/public/**").permitAll()
                        // 2. ROLE-BASED ENDPOINTS
                        // Use .hasAuthority() or .hasRole()
                        // If roles in DB/token are "ROLE_ADMIN", use .hasAuthority("ROLE_ADMIN")
                .requestMatchers("/admin/**","/product/**").hasAuthority("ROLE_ADMIN")
                .requestMatchers("/user/**","/order/**","/cart/**","/review/**").hasAuthority("ROLE_USER")
                        // 3. PROTECTED ENDPOINTS: Require any authenticated user
                        .anyRequest().authenticated())
                // Set session management to stateless (Crucial for JWT)
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .csrf(AbstractHttpConfigurer::disable)
                // Add the JWT Filter before the default Spring Security filter
                .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class)
        .build();
    }


    @Bean
    public DaoAuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
        authProvider.setUserDetailsService(customUserDetailsService);
        authProvider.setPasswordEncoder(passwordEncoder());
        return authProvider;
    }

 /*
@Autowired
public void configureGlobal(AuthenticationManagerBuilder auth) throws  Exception
{
    auth.userDetailsService(customUserDetailsService).passwordEncoder(passwordEncoder());
}

 */
    @Bean
    public PasswordEncoder passwordEncoder()
    {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration auth) throws Exception {
        return auth.getAuthenticationManager();
    }
    /*
   @Bean
    public UserDetailsService userDetailsService()
    {

        UserDetails admin= User.withUsername("yashu")
                .password("{noop}pass")
                .roles("ADMIN")
                .build();
        return new InMemoryUserDetailsManager(admin);
    }

 */


}
