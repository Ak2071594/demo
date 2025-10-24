package com.example.demo.service;

import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    // Add user
    public String addUser(String name) {
        try {
            if (name == null || name.trim().isEmpty()) {
                return "User name must be filled";
            }
            repository.save(new User(name));
            return "User added successfully";
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        } finally {
            System.out.println("addUser method executed");
        }
    }

    // Get all users
    public List<User> getAllUsers() {
        try {
            return repository.findAll();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            return List.of();
        } finally {
            System.out.println("getAllUsers executed");
        }
    }
}

