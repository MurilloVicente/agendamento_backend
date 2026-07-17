package com.exercicio.transferencia.mapper;

import com.exercicio.transferencia.dto.TransferenciaRequest;
import com.exercicio.transferencia.dto.TransferenciaResponse;
import com.exercicio.transferencia.entity.Transferencia;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface TransferenciaMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "taxa", ignore = true)
    @Mapping(target = "valorTotal", ignore = true)
    @Mapping(target = "dataAgendamento", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "usuario", ignore = true)
    Transferencia toEntity(TransferenciaRequest dto);

    TransferenciaResponse toResponse(Transferencia entity);

}
