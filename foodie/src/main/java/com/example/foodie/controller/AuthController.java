package com.example.foodie.controller;

import com.example.foodie.Entity.User;
import com.example.foodie.Service.CustomUserDetailsService;
import com.example.foodie.Service.JwtService;
import com.example.foodie.Service.UserService;
import com.example.foodie.dto.JwtResponse;
import com.example.foodie.dto.LoginRequest;
import com.example.foodie.dto.SignupRequest;
import jakarta.validation.Valid;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthenticationManager authManager;
    private final JwtService jwtService;
    private final CustomUserDetailsService userDetailsService;
    private final UserService userService;

    public AuthController(AuthenticationManager authManager, JwtService jwtService,
                          CustomUserDetailsService userDetailsService, UserService userService) {
        this.authManager = authManager;
        this.jwtService = jwtService;
        this.userDetailsService = userDetailsService;
        this.userService = userService;
    }

    @PostMapping("/signup")
    public User signup(@RequestBody @Valid SignupRequest req) {
        return userService.signup(req);
    }

    @PostMapping("/login")
    public JwtResponse login(@RequestBody @Valid LoginRequest req) {
        Authentication auth = authManager.authenticate(
                new UsernamePasswordAuthenticationToken(req.getUsername(), req.getPassword()));
        UserDetails ud = userDetailsService.loadUserByUsername(req.getUsername());
        String token = jwtService.generateToken(ud.getUsername());
        return JwtResponse.builder()
                .token(token)
                .tokenType("Bearer")
                .build();
    }
}