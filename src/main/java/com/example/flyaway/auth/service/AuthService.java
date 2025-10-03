package com.example.flyaway.auth.service;
import com.example.flyaway.user.domain.User;
import com.example.flyaway.user.repository.UserRepository;
import com.example.flyaway.user.dto.LoginUserDTO;
import com.example.flyaway.auth.dto.AuthResponseDTO;
import com.example.flyaway.security.JwtService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final JwtService jwtService;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public AuthService(UserRepository userRepository, JwtService jwtService) {
        this.userRepository = userRepository;
        this.jwtService = jwtService;
    }

    public AuthResponseDTO login(LoginUserDTO dto) {
        User user = userRepository.findByEmail(dto.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!passwordEncoder.matches(dto.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        String token = jwtService.generateToken(user.getId(), user.getEmail());
        return new AuthResponseDTO(token);
    }
}
