package com.example.smarthealthcare.service;

import com.example.smarthealthcare.dto.AuthDtos.LoginRequest;
import com.example.smarthealthcare.dto.AuthDtos.RegisterRequest;
import com.example.smarthealthcare.model.User;
import com.example.smarthealthcare.repository.UserRepository;
import com.example.smarthealthcare.security.JwtService;
import com.example.smarthealthcare.model.Role;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthService {

    private final UserRepository userRepo;
    private final PasswordEncoder encoder;
    private final JwtService jwtService;

    public AuthService(UserRepository userRepo, PasswordEncoder encoder, JwtService jwtService) {
        this.userRepo = userRepo;
        this.encoder = encoder;
        this.jwtService = jwtService;
    }

    @Transactional
    public String register(RegisterRequest req) {
        if (userRepo.existsByUsername(req.getUsername())) {
            throw new IllegalArgumentException("Username already exists");
        }
        User u = User.builder()
                .username(req.getUsername())
                .password(encoder.encode(req.getPassword()))
                .role(req.getRole() == null ? Role.PATIENT : req.getRole())
                .build();
        userRepo.save(u);
        return jwtService.generate(u.getUsername(), u.getRole().name(), 86400);
    }

    public String login(LoginRequest req) {
        User u = userRepo.findByUsername(req.getUsername())
                .orElseThrow(() -> new IllegalArgumentException("Invalid credentials"));
        if (!encoder.matches(req.getPassword(), u.getPassword())) {
            throw new IllegalArgumentException("Invalid credentials");
        }
        return jwtService.generate(u.getUsername(), u.getRole().name(), 86400);
    }
}
