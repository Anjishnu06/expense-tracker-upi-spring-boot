package com.example.expense_tracker.expense_splitter.service;

import com.example.expense_tracker.expense_splitter.entity.User;

import java.util.Optional;

public interface UserService {
    User save(User user);
    Optional<User> findByEmail(String email);
}
