package com.exercicio.transferencia.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class TransferenciaRequest {

    @Pattern(regexp = "\\d{10}")
    @NotBlank
    private String contaOrigem;

    @Pattern(regexp = "\\d{10}")
    @NotBlank
    private String contaDestino;

    @NotNull
    @Positive
    private BigDecimal valor;

    @NotNull
    @FutureOrPresent
    private LocalDate dataTransferencia;

}