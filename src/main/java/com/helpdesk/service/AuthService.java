package com.helpdesk.service;

import com.helpdesk.dto.AuthResponseDTO;
import com.helpdesk.dto.LoginRequestDTO;
import com.helpdesk.dto.RegisterRequestDTO;

/**
 * Service responsible for user registration and authentication.
 * Keeps authentication business logic in service layer.
 */
public interface AuthService {
    AuthResponseDTO register(RegisterRequestDTO requestDTO);
    AuthResponseDTO login(LoginRequestDTO requestDTO);
}

