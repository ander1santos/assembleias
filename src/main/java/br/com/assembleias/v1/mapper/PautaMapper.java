package br.com.assembleias.v1.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import br.com.assembleias.entity.Pauta;
import br.com.assembleias.v1.dto.PautaDTO;
import br.com.assembleias.v1.dto.PautaResponseDTO;

@Mapper(componentModel = "spring")
public interface PautaMapper {

    @Mapping(target = "numeroVotosSim", constant = "0")
    @Mapping(target = "numeroVotosNao", constant = "0")
    Pauta toEntity(PautaDTO dto);

    PautaDTO toDTO(Pauta entity);

    PautaResponseDTO toResponseDTO(Pauta entity);

}
