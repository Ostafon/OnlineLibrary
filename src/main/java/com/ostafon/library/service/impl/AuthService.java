package com.ostafon.library.service.impl;


import com.ostafon.library.model.enums.Roles;
import com.ostafon.library.model.entities.User;
import com.ostafon.library.model.dto.auth.AuthResponse;
import com.ostafon.library.model.dto.auth.LoginRequest;
import com.ostafon.library.model.dto.auth.RegisterRequest;
import com.ostafon.library.repo.UserRepository;
import com.ostafon.library.security.JwtService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class AuthService {

    private final UserRepository repo;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    public AuthService(UserRepository repo, PasswordEncoder passwordEncoder, JwtService jwtService, AuthenticationManager authenticationManager) {
        this.repo = repo;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.authenticationManager = authenticationManager;
    }

    public ResponseEntity<?> register(RegisterRequest req) {

        if (repo.existsByUsername(req.getUsername())) {
            return new ResponseEntity<>("User already exists",HttpStatus.BAD_REQUEST);
        }

        if (repo.existsByEmail(req.getEmail())) {
            return new ResponseEntity<>("Email is already used",HttpStatus.BAD_REQUEST);
        }

        User user = User.builder()
                .username(req.getUsername())
                .email(req.getEmail())
                .password(passwordEncoder.encode(req.getPassword()))
                .role(Roles.USER)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        repo.save(user);

        String token = jwtService.generateToken(user);

        AuthResponse authResponse = AuthResponse.builder()
                .id(user.getId())
                .token(token)
                .username(user.getUsername())
                .role(user.getRole().name())
                .expiresAt(LocalDateTime.now().plusHours(24))
                .build();

        return new ResponseEntity<>(authResponse, HttpStatus.OK);
    }

    public ResponseEntity<?> login(LoginRequest req) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        req.getUsername(),
                        req.getPassword()
                )
        );

        User user = repo.findByUsername(req.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));

        String token = jwtService.generateToken(user);

        return ResponseEntity.ok(AuthResponse.builder()
                .id(user.getId())
                .token(token)
                .username(user.getUsername())
                .role(user.getRole().name())
                .expiresAt(LocalDateTime.now().plusHours(24))
                .build());
    }
}
