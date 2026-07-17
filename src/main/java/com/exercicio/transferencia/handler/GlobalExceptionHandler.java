package com.exercicio.transferencia.handler;

import com.exercicio.transferencia.dto.ApiResponse;
import com.exercicio.transferencia.exception.BusinessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ApiResponse<String>> tratarBusinessException(
            BusinessException ex) {

        return ResponseEntity.badRequest().body(
                ApiResponse.error(ex.getMessage(), 400)
        );

    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<List<String>>> tratarValidacao(
            MethodArgumentNotValidException ex) {

        List<String> erros = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(e -> e.getField() + ": " + e.getDefaultMessage())
                .collect(Collectors.toList());

        return ResponseEntity.badRequest().body(
                ApiResponse.<List<String>>builder()
                        .success(false)
                        .message("Erro de validação.")
                        .data(erros)
                        .timestamp(LocalDateTime.now())
                        .statusCode(400)
                        .build()
        );

    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<String>> tratarException(
            Exception ex) {

        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ApiResponse.error(ex.getMessage(), 500));

    }

}
