package com.example.auth_api.auth.controller;

import com.example.auth_api.process.dto.ProcessLogDto;
import com.example.auth_api.auth.service.AuthService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private static final Logger log = LoggerFactory.getLogger(AuthController.class);
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody ProcessLogDto processLogDto) {
        log.info("called login: email = {}", processLogDto.getEmail());
        try {
            return ResponseEntity.status(HttpStatus.OK).body(authService.login(processLogDto));
        } catch (BadCredentialsException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody ProcessLogDto processLogDto) {
        log.info("called register: email = {}", processLogDto.getEmail());
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(authService.register(processLogDto));
        } catch (BadCredentialsException e) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }
    }
}
