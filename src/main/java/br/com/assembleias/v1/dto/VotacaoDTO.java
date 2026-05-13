package br.com.assembleias.v1.dto;

import br.com.assembleias.web.domain.OnCreate;
import br.com.assembleias.web.domain.OnUpdate;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Null;

public record VotacaoDTO( 
    @Null(groups = OnCreate.class, message = "Atributo id não deve ser informado na inclusão.")
    @NotNull(groups = OnUpdate.class, message = "Atributo id deve ser informado na alteração.")
    @Digits(integer = 20, fraction = 0, message = "Atributo id deve conter no máximo 20 dígitos inteiros.")
    Long id,

    @NotNull(message = "O campo idSessao é obrigatório")
    Long idSessao,
    
    @NotNull(message = "O campo idAssociado é obrigatório")
    Long idAssociado,

    @NotNull(message = "O campo voto é obrigatório")
    Boolean voto

) {}
