package com.example.expense_tracker.expense_splitter.controller;

import com.example.expense_tracker.expense_splitter.dto.*;
import com.example.expense_tracker.expense_splitter.entity.User;
import com.example.expense_tracker.expense_splitter.service.JwtService;
import com.example.expense_tracker.expense_splitter.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {
    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private JwtService jwtService;
    @Autowired
    private UserService userService;
    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterDto dto) {
        User user = new User(dto.getEmail(), dto.getName(), passwordEncoder.encode(dto.getPassword()));
        userService.save(user);
        RegisterResponse registerResponse = new RegisterResponse("User registered successfully",dto.getEmail(),dto.getName());
        return ResponseEntity.ok(registerResponse);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginDto dto) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(dto.getEmail(), dto.getPassword())
        );
        String token = jwtService.generateToken(dto.getEmail());
        LoginResponse loginResponse = new LoginResponse("Login successful",token);
        return ResponseEntity.ok(loginResponse);
    }
}
