package com.example.flutterapi;

import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Integer> {
    // Spring Data JPA will automatically provide methods like:
    // save(), findById(), findAll(), deleteById(), etc.
}