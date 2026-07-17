package com.exercicio.transferencia.controller;

import com.exercicio.transferencia.dto.UsuarioRequest;
import com.exercicio.transferencia.dto.UsuarioResponse;
import com.exercicio.transferencia.service.UsuarioService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/usuarios")
@RequiredArgsConstructor
@Tag(name = "Usuários", description = "Endpoints para gerenciamento de usuários")
public class UsuarioController {

    private final UsuarioService usuarioService;

    @PostMapping
    @Operation(summary = "Criar novo usuário", description = "Cria uma nova conta de usuário")
    public ResponseEntity<UsuarioResponse> criar(
            @Valid
            @RequestBody
            UsuarioRequest usuarioRequest) {

        UsuarioResponse response = usuarioService.criarUsuario(usuarioRequest);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }
}
