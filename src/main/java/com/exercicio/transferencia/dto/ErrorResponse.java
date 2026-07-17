package com.exercicio.transferencia.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
public class ErrorResponse {

    private LocalDateTime timestamp;

    private Integer status;

    private String erro;

    private String mensagem;

    private List<String> detalhes;

}