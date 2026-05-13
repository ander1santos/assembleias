package br.com.assembleias.v1.mapper;

import org.mapstruct.Mapper;

import br.com.assembleias.entity.Associado;
import br.com.assembleias.v1.dto.AssociadoDTO;

@Mapper(componentModel = "spring")
public interface AssociadoMapper {

    AssociadoDTO toDTO(Associado associado);
    
    Associado toEntity(AssociadoDTO dto);
}
