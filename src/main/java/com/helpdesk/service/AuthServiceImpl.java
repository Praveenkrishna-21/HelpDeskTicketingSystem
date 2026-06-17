package com.helpdesk.service;

import com.helpdesk.dto.AuthResponseDTO;
import com.helpdesk.dto.LoginRequestDTO;
import com.helpdesk.dto.RegisterRequestDTO;
import com.helpdesk.entity.Role;
import com.helpdesk.entity.User;
import com.helpdesk.repository.UserRepository;
import com.helpdesk.security.JwtService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

/**
 * Simple implementation of AuthService.
 * Uses BCrypt to hash passwords and JwtService to create tokens.
 */
@Service
public class AuthServiceImpl implements AuthService {

    private final AuthenticationManager authenticationManager;

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthServiceImpl(AuthenticationManager authenticationManager, UserRepository userRepository,
                           PasswordEncoder passwordEncoder,
                           JwtService jwtService) {
        this.authenticationManager = authenticationManager;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    @Override
    public AuthResponseDTO register(RegisterRequestDTO requestDTO) {
        // Check if email already exists
        if (userRepository.existsByEmail(requestDTO.getEmail())) {
            throw new IllegalArgumentException("Email already registered");
        }

        // Encrypt password before saving
        String encodedPassword = passwordEncoder.encode(requestDTO.getPassword());

        User user = new User();
        user.setName(requestDTO.getName());
        user.setEmail(requestDTO.getEmail());
        user.setPassword(encodedPassword);
        user.setRole(Role.USER); // Default role

        userRepository.save(user);

        String token = jwtService.generateToken(user.getEmail());
        Role role = user.getRole();
        return new AuthResponseDTO(token, "User registered successfully",role);
    }

    @Override
    public AuthResponseDTO login(LoginRequestDTO requestDTO) {
        User user = userRepository.findByEmail(requestDTO.getEmail())
                .orElseThrow(() -> new BadCredentialsException("Invalid email or password"));

        if (!passwordEncoder.matches(requestDTO.getPassword(), user.getPassword())) {
            throw new BadCredentialsException("Invalid email or password");
        }
        Role role = user.getRole();

        String token = jwtService.generateToken(user.getEmail());
        return new AuthResponseDTO(token, "Login successful", role);
    }
}

