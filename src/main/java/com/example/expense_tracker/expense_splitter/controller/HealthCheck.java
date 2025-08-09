package com.example.expense_tracker.expense_splitter.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthCheck {

    @GetMapping("/hello")
    public ResponseEntity<?> healthCheck() {
        return ResponseEntity.ok("Server is running");
    }
}
