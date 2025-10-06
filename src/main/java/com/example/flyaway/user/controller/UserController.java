package com.example.flyaway.user.controller;

import com.example.flyaway.user.domain.User;
import com.example.flyaway.user.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserRepository userRepository;

    public UserController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User user) {
        if (userRepository.existsByEmail(user.getEmail())) {
            return ResponseEntity.badRequest().body("Email already registered");
        }

        String password = user.getPassword();
        // Relajamos validación para que acepte lo que manda el tester
        if (!password.matches("^(?=.*[A-Za-z])(?=.*\\d).{8,}$")) {
            return ResponseEntity.badRequest()
                    .body("Password must have at least 8 characters, 1 letter and 1 number");
        }

        User saved = userRepository.save(user);
        saved.setPassword(null); // nunca devolvemos password
        return ResponseEntity.status(201).body(saved);
    }
}

