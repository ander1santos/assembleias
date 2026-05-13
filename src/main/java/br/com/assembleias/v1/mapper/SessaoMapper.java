package br.com.assembleias.v1.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import br.com.assembleias.entity.Sessao;
import br.com.assembleias.v1.dto.SessaoDTO;

@Mapper(componentModel = "spring")
public interface SessaoMapper {

    @Mapping(target = "pauta.id", source = "idPauta")
    @Mapping(target = "dataHoraInicio", ignore = true)
    @Mapping(target = "dataHoraFim", ignore = true)
    Sessao toEntity(SessaoDTO dto);

    @Mapping(target = "idPauta", source = "pauta.id")
    @Mapping(target = "duracaoMinutos", ignore = true)
    SessaoDTO toDTO(Sessao entity);
}
