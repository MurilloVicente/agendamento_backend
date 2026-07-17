package com.exercicio.transferencia.service;

import com.exercicio.transferencia.exception.BusinessException;
import com.exercicio.transferencia.model.RegraTaxa;
import com.exercicio.transferencia.model.ResultadoCalculoTaxa;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class CalculaTaxaService {

    private static final List<RegraTaxa> REGRAS = List.of(

            RegraTaxa.builder()
                    .diaInicial(0)
                    .diaFinal(0)
                    .taxaFixa(new BigDecimal("3.00"))
                    .percentual(new BigDecimal("0.025"))
                    .build(),

            RegraTaxa.builder()
                    .diaInicial(1)
                    .diaFinal(10)
                    .taxaFixa(new BigDecimal("12.00"))
                    .percentual(BigDecimal.ZERO)
                    .build(),

            RegraTaxa.builder()
                    .diaInicial(11)
                    .diaFinal(20)
                    .taxaFixa(BigDecimal.ZERO)
                    .percentual(new BigDecimal("0.082"))
                    .build(),

            RegraTaxa.builder()
                    .diaInicial(21)
                    .diaFinal(30)
                    .taxaFixa(BigDecimal.ZERO)
                    .percentual(new BigDecimal("0.069"))
                    .build(),

            RegraTaxa.builder()
                    .diaInicial(31)
                    .diaFinal(40)
                    .taxaFixa(BigDecimal.ZERO)
                    .percentual(new BigDecimal("0.047"))
                    .build(),

            RegraTaxa.builder()
                    .diaInicial(41)
                    .diaFinal(50)
                    .taxaFixa(BigDecimal.ZERO)
                    .percentual(new BigDecimal("0.017"))
                    .build()

    );

    public ResultadoCalculoTaxa calcular(long dias, BigDecimal valor) {

        RegraTaxa regra = REGRAS.stream()
                .filter(_regra ->
                        dias >= _regra.getDiaInicial() &&
                                dias <= _regra.getDiaFinal())
                .findFirst()
                .orElseThrow(() ->
                        new BusinessException("Não existe taxa aplicável para essa data."));

        BigDecimal taxa = regra.getTaxaFixa()
                .add(valor.multiply(regra.getPercentual()));

        return ResultadoCalculoTaxa.builder()
                .taxa(taxa)
                .valorTotal(valor.add(taxa))
                .build();
    }

}