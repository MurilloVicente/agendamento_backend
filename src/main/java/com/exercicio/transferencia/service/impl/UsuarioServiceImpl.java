package com.exercicio.transferencia.service.impl;

import com.exercicio.transferencia.dto.UsuarioRequest;
import com.exercicio.transferencia.dto.UsuarioResponse;
import com.exercicio.transferencia.entity.Usuario;
import com.exercicio.transferencia.exception.BusinessException;
import com.exercicio.transferencia.mapper.UsuarioMapper;
import com.exercicio.transferencia.repository.UsuarioRepository;
import com.exercicio.transferencia.service.UsuarioService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final UsuarioMapper usuarioMapper;
    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public UsuarioResponse criarUsuario(UsuarioRequest usuarioRequest) {
        log.info("Criando novo usuário com CPF: {}", usuarioRequest.getCpf());


        if (usuarioRepository.existsByCpf(usuarioRequest.getCpf())) {
            throw new BusinessException("CPF ja cadastrado.");
        }

        Usuario usuario = usuarioMapper.toEntity(usuarioRequest);

        usuario.setSenha(passwordEncoder.encode(usuarioRequest.getSenha()));
        usuario.setConta(gerarNumeroConta());
        
        usuarioRepository.save(usuario);
        log.info("Usuário criado com sucesso. ID: {}", usuario.getId());

        return usuarioMapper.toResponse(usuario);
    }

    private String gerarNumeroConta() {
        return UUID.randomUUID().toString().substring(0, 16).toUpperCase();
    }

}
