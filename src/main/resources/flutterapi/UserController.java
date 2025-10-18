package com.example.flutterapi;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController // Marks this class as a controller for handling REST requests
@RequestMapping("/api/users") // Base URL for all endpoints in this class
public class UserController {

    @Autowired // Automatically injects an instance of UserRepository
    private UserRepository userRepository;

    // GET Request to fetch all users
    @GetMapping
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // POST Request to create a new user
    @PostMapping
    public User createUser(@RequestBody User user) {
        return userRepository.save(user);
    }
}