package com.example.NSBM.Student.Hub.repository;

import com.example.NSBM.Student.Hub.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

// User repository for security
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
}
