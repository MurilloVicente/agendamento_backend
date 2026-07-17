package com.exercicio.transferencia.dto;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Builder
public class TransferenciaResponse {

    private Long id;

    private String contaOrigem;

    private String contaDestino;

    private BigDecimal valor;

    private BigDecimal taxa;

    private BigDecimal valorTotal;

    private LocalDate dataTransferencia;

    private LocalDate dataAgendamento;

    private String status;

}