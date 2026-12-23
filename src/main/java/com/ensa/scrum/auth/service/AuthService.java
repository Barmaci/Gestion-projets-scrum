package com.ensa.scrum.auth.service;

import com.ensa.scrum.audit.Audited;
import com.ensa.scrum.auth.AuthUserServiceDetails;
import com.ensa.scrum.auth.dto.AuthResponse;
import com.ensa.scrum.auth.dto.LoginRequest;
import com.ensa.scrum.auth.dto.RegisterRequest;
import com.ensa.scrum.entity.User;
import com.ensa.scrum.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;
// Service for user registration and login.

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final AuthUserServiceDetails userDetailsService;
    private final JwtService jwtService;

    // Registers a new user.
    public AuthResponse register(RegisterRequest request) {
        Optional.of(request.email())
                .filter(email -> !userRepository.existsByEmail(email))
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.CONFLICT, "Email is already registered"));

        User user = new User();
        user.setName(request.name());
        user.setEmail(request.email());
        user.setPassword(passwordEncoder.encode(request.password()));
        userRepository.save(user);

        return new AuthResponse(jwtService.generateToken(userDetailsService.loadUserByUsername(request.email())));
    }

    // Authenticates a user and returns an access token.
    @Audited(action = "LOGIN")
    public AuthResponse login(LoginRequest request) {
        Authentication authentication;
        try {
            authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.email(), request.password()));
        } catch (BadCredentialsException exception) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid email or password", exception);
        }
        return new AuthResponse(jwtService.generateToken((UserDetails) authentication.getPrincipal()));
    }
}
