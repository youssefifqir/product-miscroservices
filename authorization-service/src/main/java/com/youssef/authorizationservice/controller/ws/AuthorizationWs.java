package com.youssef.authorizationservice.controller.ws;

import com.youssef.authorizationservice.controller.dto.request.AuthRequestDto;
import com.youssef.authorizationservice.controller.dto.response.AuthResponseDto;
import com.youssef.authorizationservice.service.facade.AuthorizationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
@Slf4j
public class AuthorizationWs {

    private final AuthorizationService authorizationService;

    @PostMapping("/verify")
    public ResponseEntity<AuthResponseDto> verifyAuth(@Valid @RequestBody AuthRequestDto requestDto) {
        log.info("Received auth verification request for user: {}", requestDto.getUsername());

        AuthResponseDto response = authorizationService.authenticate(
                requestDto.getUsername(),
                requestDto.getPassword(),
                requestDto.getRole()
        );

        if (response.isAuthenticated()) {
            return ResponseEntity.ok(response);
        } else {
            return ResponseEntity.status(401).body(response);
        }
    }

    @PostMapping("/verify-headers")
    public ResponseEntity<AuthResponseDto> verifyAuthFromHeaders(
            @RequestHeader("username") String username,
            @RequestHeader("password") String password,
            @RequestHeader("role") String role) {

        log.info("Received auth verification request from headers for user: {}", username);

        AuthResponseDto response = authorizationService.authenticate(username, password, role);

        if (response.isAuthenticated()) {
            return ResponseEntity.ok(response);
        } else {
            return ResponseEntity.status(401).body(response);
        }
    }
}