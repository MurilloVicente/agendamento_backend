package com.exercicio.transferencia.service.impl;

import com.exercicio.transferencia.dto.TransferenciaRequest;
import com.exercicio.transferencia.dto.TransferenciaResponse;
import com.exercicio.transferencia.entity.Transferencia;
import com.exercicio.transferencia.enums.StatusTransferencia;
import com.exercicio.transferencia.exception.BusinessException;
import com.exercicio.transferencia.mapper.TransferenciaMapper;
import com.exercicio.transferencia.model.ResultadoCalculoTaxa;
import com.exercicio.transferencia.repository.TransferenciaRepository;
import com.exercicio.transferencia.service.CalculaTaxaService;
import com.exercicio.transferencia.service.TransferenciaService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class TransferenciaServiceImpl implements TransferenciaService {

    private final TransferenciaRepository repository;
    private final TransferenciaMapper mapper;
    private final CalculaTaxaService calculadoraTaxaService;

    @Override
    @Transactional
    public TransferenciaResponse agendar(TransferenciaRequest request) {
        log.info("Iniciando agendamento de transferencia.");

        long dias = ChronoUnit.DAYS.between(
                LocalDate.now(),
                request.getDataTransferencia());

        ResultadoCalculoTaxa resultado =
                calculadoraTaxaService.calcular(
                        dias,
                        request.getValor());

        Transferencia transferencia = mapper.toEntity(request);

        transferencia.setTaxa(resultado.getTaxa());
        transferencia.setValorTotal(resultado.getValorTotal());
        transferencia.setStatus(StatusTransferencia.AGENDADA);
        transferencia.setDataAgendamento(LocalDate.now());

        repository.save(transferencia);

        log.info("Transferencia {} agendada com sucesso.", transferencia.getId());

        return mapper.toResponse(transferencia);
    }

    @Override
    @Transactional(readOnly = true)
    public List<TransferenciaResponse> listar() {
        return repository.findAll()
                .stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public TransferenciaResponse buscar(Long id) {
        Transferencia transferencia = repository.findById(id)
                .orElseThrow(() -> new BusinessException("Transferencia nao encontrada."));

        return mapper.toResponse(transferencia);
    }

    @Override
    @Transactional
    public void cancelar(Long id) {
        Transferencia transferencia = repository.findById(id)
                .orElseThrow(() -> new BusinessException("Transferencia nao encontrada."));

        transferencia.setStatus(StatusTransferencia.CANCELADA);

        log.info("Transferencia {} cancelada.", id);
    }
}
