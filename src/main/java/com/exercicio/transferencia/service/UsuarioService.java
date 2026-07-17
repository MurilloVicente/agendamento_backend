package com.exercicio.transferencia.service;

import com.exercicio.transferencia.dto.TransferenciaRequest;
import com.exercicio.transferencia.dto.TransferenciaResponse;
import com.exercicio.transferencia.dto.UsuarioRequest;
import com.exercicio.transferencia.dto.UsuarioResponse;
import com.exercicio.transferencia.entity.Usuario;

import java.util.List;

public interface UsuarioService {

    UsuarioResponse criarUsuario(UsuarioRequest usuarioRequest);
}