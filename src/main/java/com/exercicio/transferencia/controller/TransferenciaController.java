package com.exercicio.transferencia.controller;

import com.exercicio.transferencia.dto.*;
import com.exercicio.transferencia.service.TransferenciaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.List;

@RestController
@RequestMapping("/transferencias")
@RequiredArgsConstructor
@Tag(name = "Transferências", description = "Endpoints para gerenciamento de transferências financeiras")
@SecurityRequirement(name = "bearerAuth")
public class TransferenciaController {

    private final TransferenciaService transferenciaService;


    @PostMapping
    @Operation(summary = "Agendar nova transferência", description = "Cria uma nova transferência com data agendada")
    public ResponseEntity<ApiResponse<TransferenciaResponse>> agendar(
            @Valid
            @RequestBody
            TransferenciaRequest request){

        TransferenciaResponse response = transferenciaService.agendar(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.created(response, "Transferência agendada com sucesso"));

    }

    @GetMapping
    @Operation(summary = "Listar transferências", description = "Retorna lista de todas as transferências")
    public ResponseEntity<ApiResponse<List<TransferenciaResponse>>> listar(){

        return ResponseEntity.ok(
                ApiResponse.success(transferenciaService.listar(), "Transferências listadas com sucesso")
        );

    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar transferência por ID", description = "Retorna os detalhes de uma transferência específica")
    public ResponseEntity<ApiResponse<TransferenciaResponse>> buscar(
            @PathVariable Long id){

        return ResponseEntity.ok(
                ApiResponse.success(transferenciaService.buscar(id), "Transferência encontrada")
        );

    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Cancelar transferência", description = "Cancela uma transferência agendada")
    public ResponseEntity<ApiResponse<Void>> cancelar(
            @PathVariable Long id){

        transferenciaService.cancelar(id);

        return ResponseEntity.ok(
                ApiResponse.success(null, "Transferência cancelada com sucesso")
        );

    }

}
