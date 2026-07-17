package com.exercicio.transferencia.model;

import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;

@Getter
@Builder
public class RegraTaxa {

    private int diaInicial;

    private int diaFinal;

    private BigDecimal taxaFixa;

    private BigDecimal percentual;

}