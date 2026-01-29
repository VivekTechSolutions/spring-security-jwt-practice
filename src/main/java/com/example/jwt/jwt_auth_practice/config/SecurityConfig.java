package com.example.jwt.jwt_auth_practice.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
            .csrf(csrf -> csrf.disable()) // disable CSRF for Postman/testing
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/register", "/login").permitAll() // allow register & login
                .anyRequest().authenticated()                        // protect other endpoints later
            )
            .httpBasic(httpBasic -> httpBasic.disable())  // disable basic auth
            .formLogin(form -> form.disable());           // disable default form login

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();  // used to encrypt passwords
    }
}