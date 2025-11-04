package com.youssef.authorizationservice.service.facade;

import com.youssef.authorizationservice.controller.dto.response.AuthResponseDto;

public interface AuthorizationService {
    AuthResponseDto authenticate(String username, String password, String role);
}