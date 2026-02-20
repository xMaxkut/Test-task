package com.example.auth_api.auth.service;

import com.example.auth_api.auth.dto.JwtResponse;
import com.example.auth_api.auth.dto.RegisterResponse;
import com.example.auth_api.auth.entity.User;
import com.example.auth_api.auth.repository.UserRepository;
import com.example.auth_api.process.dto.ProcessLogDto;
import com.example.auth_api.security.JwtService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository repository;
    private final AuthenticationManager authenticationManager;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(UserRepository repository,
                       AuthenticationManager authenticationManager,
                       PasswordEncoder passwordEncoder,
                       JwtService jwtService) {
        this.repository = repository;
        this.authenticationManager = authenticationManager;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public JwtResponse login(ProcessLogDto processLogDto) {

        Authentication authentication;

        try {
            authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            processLogDto.getEmail(),
                            processLogDto.getPassword()
                    )
            );
        } catch (BadCredentialsException e) {
            throw new BadCredentialsException("Invalid email or password");
        }

        String jwt = jwtService.generateToken(authentication);

        return new JwtResponse(jwt);
    }

    public RegisterResponse register(ProcessLogDto processLogDto) {

        if (repository.existsByEmail(processLogDto.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        if (processLogDto.getPassword() == null || processLogDto.getPassword().isBlank()) {
            throw new RuntimeException("Password is required");
        }


        User user = new User();
        user.setEmail(processLogDto.getEmail());
        user.setPassword(passwordEncoder.encode(processLogDto.getPassword()));

        var saved = repository.save(user);

        return new RegisterResponse(saved.getId(), saved.getEmail());
    }
}
