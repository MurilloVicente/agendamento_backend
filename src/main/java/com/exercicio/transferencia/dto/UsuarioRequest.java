package com.exercicio.transferencia.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class UsuarioRequest {

    @NotBlank
    private String nome;

    @NotBlank
    private String senha;

    @NotBlank
    @Pattern(regexp = "\\d{11}")
    private String cpf;

}
