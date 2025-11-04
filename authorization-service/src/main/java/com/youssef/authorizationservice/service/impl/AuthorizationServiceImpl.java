package com.youssef.authorizationservice.service.impl;

import com.youssef.authorizationservice.controller.dto.response.AuthResponseDto;
import com.youssef.authorizationservice.domain.User;
import com.youssef.authorizationservice.repository.UserRepository;
import com.youssef.authorizationservice.service.facade.AuthorizationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthorizationServiceImpl implements AuthorizationService {

    private final UserRepository userRepository;

    @Override
    public AuthResponseDto authenticate(String username, String password, String role) {
        log.info("Authentication attempt for username: {}, role: {}", username, role);

        Optional<User> userOpt = userRepository.findByUsername(username);

        if (userOpt.isEmpty()) {
            log.warn("User not found: {}", username);
            return new AuthResponseDto(false, username, role, "User not found");
        }

        User user = userOpt.get();

        // Check password
        if (!user.getPassword().equals(password)) {
            log.warn("Invalid password for user: {}", username);
            return new AuthResponseDto(false, username, role, "Invalid password");
        }

        // Check role
        if (!user.getRole().equalsIgnoreCase(role)) {
            log.warn("Invalid role for user: {}. Expected: {}, Got: {}", username, user.getRole(), role);
            return new AuthResponseDto(false, username, role, "Invalid role");
        }

        log.info("Authentication successful for user: {}, role: {}", username, role);
        return new AuthResponseDto(true, username, role, "Authentication successful");
    }
}