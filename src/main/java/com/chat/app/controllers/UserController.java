package com.chat.app.controllers;

import com.chat.app.models.User;
import com.chat.app.service.JwtService;
import com.chat.app.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.security.PublicKey;

@RestController
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    AuthenticationManager authenticationManager;

    @Autowired
    private JwtService jwtService;

    @PostMapping("register")
    public User register(@RequestBody User user){
        userService.saveUser(user);
        return user;
    }

    @PostMapping("login")
    public String login(@RequestBody User user){
       Authentication auth = authenticationManager
               .authenticate(new UsernamePasswordAuthenticationToken(user.getUsername(), user.getPassword()));

       if(auth.isAuthenticated()) return jwtService.generateToken(user.getUsername());
       else return  "login failed";
    }
}
