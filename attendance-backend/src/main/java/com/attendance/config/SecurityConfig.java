package com.attendance.config;

import com.attendance.entity.User;
import com.attendance.exception.UserNotFoundException;
import com.attendance.repository.UserRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import java.util.Arrays;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {

   // private final UserRepository userRepository;
    //public SecurityConfig(UserRepository userRepository) {
    //    this.userRepository = userRepository;
   // }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())                 // disable CSRF
                .authorizeHttpRequests(auth -> auth.anyRequest().permitAll()); // allow all requests
        return http.build();


    }

    //for now
 /*   @Bean
    public UserDetailsService userDetailsService() {
        return username -> {
            User user = userRepository.findById()
                    .orElseThrow(() -> new UserNotFoundException("User not found: " + username));
            return new org.springframework.security.core.userdetails.User(
                    user.getId(),
                    user.getPassword(),
                    // Convert your custom Role enum to Spring Security's GrantedAuthority
                    Arrays.asList(() -> "ROLE_" + user.getRole().name())
            );
        };
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable()) // Disable CSRF for API (consider enabling for web apps)
                .authorizeHttpRequests(authorize -> authorize
                        .requestMatchers("/api/auth/**").permitAll() // Public endpoints for login/registration
                        .anyRequest().authenticated() // All other requests need authentication
                )
                .httpBasic(httpBasic -> {}) // Basic HTTP Authentication for simplicity in this example
        // .formLogin(form -> form.permitAll()) // Or use form-based login
        // .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)) // For JWT
        ;
        return http.build();
    }
    */

}
