package br.com.assembleias.v1.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import br.com.assembleias.entity.Votacao;
import br.com.assembleias.v1.dto.VotacaoDTO;

@Mapper(componentModel = "spring")
public interface VotacaoMapper {

    @Mapping(target = "sessao.id", source = "idSessao")
    @Mapping(target = "associado.id", source = "idAssociado")
    Votacao toEntity(VotacaoDTO dto);

    @Mapping(source = "sessao.id", target = "idSessao")
    @Mapping(source = "associado.id", target = "idAssociado")
    VotacaoDTO toDTO(Votacao entity);
}
