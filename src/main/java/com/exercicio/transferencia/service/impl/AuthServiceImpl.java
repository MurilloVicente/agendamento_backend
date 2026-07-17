package com.exercicio.transferencia.service.impl;

import com.exercicio.transferencia.dto.auth.AuthResponse;
import com.exercicio.transferencia.dto.auth.LoginRequest;
import com.exercicio.transferencia.entity.Usuario;
import com.exercicio.transferencia.exception.BusinessException;
import com.exercicio.transferencia.repository.UsuarioRepository;
import com.exercicio.transferencia.security.JwtService;
import com.exercicio.transferencia.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    @Override
    public AuthResponse login(LoginRequest request) {
        Usuario usuario = usuarioRepository.findByCpf(request.getCpf())
                .orElseThrow(() -> new BusinessException("CPF ou senha invalidos."));

        if (!passwordEncoder.matches(request.getSenha(), usuario.getSenha())) {
            throw new BusinessException("CPF ou senha invalidos.");
        }

        return AuthResponse.builder()
                .token(jwtService.gerarToken(usuario))
                .tokenType("Bearer")
                .expiresIn(jwtService.getExpiresInSeconds())
                .build();
    }
}
