package com.exercicio.transferencia.service;

import com.exercicio.transferencia.dto.TransferenciaRequest;
import com.exercicio.transferencia.dto.TransferenciaResponse;

import java.util.List;

public interface TransferenciaService {

    TransferenciaResponse agendar(TransferenciaRequest request);

    List<TransferenciaResponse> listar();

    TransferenciaResponse buscar(Long id);

    void cancelar(Long id);

}