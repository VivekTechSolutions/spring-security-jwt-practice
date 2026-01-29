package com.example.jwt.jwt_auth_practice.auth;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.jwt.jwt_auth_practice.dto.LoginRequest;
import com.example.jwt.jwt_auth_practice.entity.User;
import com.example.jwt.jwt_auth_practice.service.UserService;
import com.example.jwt.jwt_auth_practice.util.JwtUtil;

@RestController
public class AuthController {

    @Autowired
    private UserService userService;

   
    @Autowired
    private JwtUtil jwtUtil;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    
    @PostMapping("/register")
    public String registerUsers(@RequestBody User user) {
        userService.registerUser(user);
        return "User registered successfully";
    }
    
    

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request) {
        // 1. Find user by username
        User user = userService.findByUsername(request.getUsername());
        if (user == null) {
            return "Invalid username";
        }

        // 2. Check password
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            return "Invalid password";
        }

        // 3. Generate JWT
        return jwtUtil.generateToken(user.getUsername());
    }

}
