package com.example.jwt.jwt_auth_practice.auth;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.jwt.jwt_auth_practice.entity.User;
import com.example.jwt.jwt_auth_practice.service.UserService;

@RestController
public class AuthController {

    @Autowired
    private UserService userService;

   
    
    @PostMapping("/register")
    public String registerUsers(@RequestBody User user) {
        userService.registerUser(user);
        return "User registered successfully";
    }

}
