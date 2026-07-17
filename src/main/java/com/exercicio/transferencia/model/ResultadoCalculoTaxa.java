package com.exercicio.transferencia.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
@AllArgsConstructor
public class ResultadoCalculoTaxa {

    private BigDecimal taxa;

    private BigDecimal valorTotal;

}