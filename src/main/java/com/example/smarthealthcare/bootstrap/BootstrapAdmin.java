package com.example.smarthealthcare.bootstrap;

import com.example.smarthealthcare.model.Role;
import com.example.smarthealthcare.model.User;
import com.example.smarthealthcare.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class BootstrapAdmin implements CommandLineRunner {
    private final UserRepository repo;
    private final PasswordEncoder encoder;

    @Override
    public void run(String... args) {
        repo.findByUsername("admin").orElseGet(() ->
                repo.save(User.builder()
                        .username("admin")
                        .password(encoder.encode("admin"))
                        .role(Role.ADMIN)
                        .build())
        );
    }
}

