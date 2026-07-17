package com.exercicio.transferencia.controller;

import com.exercicio.transferencia.dto.ApiResponse;
import com.exercicio.transferencia.dto.auth.AuthResponse;
import com.exercicio.transferencia.dto.auth.LoginRequest;
import com.exercicio.transferencia.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@Tag(name = "Autenticacao", description = "Endpoints para autenticacao e emissao de JWT")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    @Operation(summary = "Autenticar usuario", description = "Retorna um token JWT para acessar os endpoints de transferencias")
    public ResponseEntity<ApiResponse<AuthResponse>> login(
            @Valid
            @RequestBody
            LoginRequest request) {

        return ResponseEntity.ok(
                ApiResponse.success(authService.login(request), "Login realizado com sucesso")
        );
    }
}
