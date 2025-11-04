package com.youssef.gateway.client;

import com.youssef.gateway.dto.AuthResponseDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;

@FeignClient(name = "AUTHORIZATION-SERVICE")
public interface AuthorizationClient {

    @PostMapping("/api/v1/auth/verify-headers")
    AuthResponseDto verifyAuth(
            @RequestHeader("username") String username,
            @RequestHeader("password") String password,
            @RequestHeader("role") String role
    );
}