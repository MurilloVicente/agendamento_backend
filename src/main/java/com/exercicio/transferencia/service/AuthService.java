package com.exercicio.transferencia.service;

import com.exercicio.transferencia.dto.auth.AuthResponse;
import com.exercicio.transferencia.dto.auth.LoginRequest;

public interface AuthService {

    AuthResponse login(LoginRequest request);
}
