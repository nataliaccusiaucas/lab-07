package com.example.flyaway.auth.controller;

import com.example.flyaway.auth.dto.AuthResponseDTO;
import com.example.flyaway.security.JwtService;
import com.example.flyaway.user.domain.User;
import com.example.flyaway.user.dto.LoginUserDTO;
import com.example.flyaway.user.repository.UserRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthController(UserRepository userRepository,
                          PasswordEncoder passwordEncoder,
                          JwtService jwtService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginUserDTO dto) {
        // Buscar usuario por email
        Optional<User> userOpt = userRepository.findByEmail(dto.getEmail());

        // Si no existe el usuario o la contraseña no coincide → 400
        if (userOpt.isEmpty() || 
            !passwordEncoder.matches(dto.getPassword(), userOpt.get().getPassword())) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Invalid credentials");
        }

        User user = userOpt.get();

        // Generar token JWT
        String token = jwtService.generateToken(user.getId(), user.getEmail());

        return ResponseEntity.ok(new AuthResponseDTO(token));
    }
}

