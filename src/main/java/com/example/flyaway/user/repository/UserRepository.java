package com.example.flyaway.user.repository;

import com.example.flyaway.user.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    // Verifica si ya existe un usuario con ese email
    boolean existsByEmail(String email);

    // Recupera un usuario por email (lo usas en login)
    Optional<User> findByEmail(String email);
}
