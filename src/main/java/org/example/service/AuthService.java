package org.example.service;

import lombok.RequiredArgsConstructor;
import org.example.exception.EmailAlreadyRegisteredException;
import org.example.model.dto.RegisterRequest;
import org.example.model.entity.User;
import org.example.model.enums.UserRole;
import org.example.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public void register(RegisterRequest request) {
        registerWithRole(request, UserRole.ROLE_USER);
    }

    public void registerAdmin(RegisterRequest request) {
        registerWithRole(request, UserRole.ROLE_ADMIN);
    }

    private void registerWithRole(RegisterRequest request, UserRole role) {
        // ПРОВЕРЯЕМ УНИКАЛЬНОСТЬ
        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new EmailAlreadyRegisteredException("Email уже зарегистрирован");
        }

        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(role);
        user.setCreatedAt(LocalDateTime.now());
        userRepository.save(user);
    }
}