package com.exercicio.transferencia.mapper;

import com.exercicio.transferencia.dto.UsuarioRequest;
import com.exercicio.transferencia.dto.UsuarioResponse;
import com.exercicio.transferencia.entity.Usuario;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UsuarioMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "conta", ignore = true)
    @Mapping(target = "transferencias", ignore = true)
    Usuario toEntity(UsuarioRequest dto);

    @Mapping(target = "id", source = "id")
    @Mapping(target = "nome", source = "nome")
    @Mapping(target = "cpf", source = "cpf")
    @Mapping(target = "conta", source = "conta")
    UsuarioResponse toResponse(Usuario entity);

}