package com.andrew.spring_security.service;

import com.andrew.spring_security.controller.models.AuthResponse;
import com.andrew.spring_security.controller.models.AuthenticationRequest;
import com.andrew.spring_security.controller.models.RegisterRequest;

public interface AuthService {
    AuthResponse register (RegisterRequest request);

    AuthResponse authenticate (AuthenticationRequest request);
}
