package br.com.assembleias.v1.dto;

import br.com.assembleias.web.domain.OnCreate;
import br.com.assembleias.web.domain.OnUpdate;

import org.hibernate.validator.constraints.br.CPF;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Null;

public record AssociadoDTO(
    @Null(groups = OnCreate.class, message = "Atributo id não deve ser informado na inclusão.")
    @NotNull(groups = OnUpdate.class, message = "Atributo id deve ser informado na alteração.")
    @Digits(integer = 20, fraction = 0, message = "Atributo id deve conter no máximo 20 dígitos inteiros.")
    Long id,

    @NotBlank(message = "O campo cpf é obrigatório")
    @CPF(message = "CPF inválido")
    String cpf,

    @NotBlank(message = "O campo nome é obrigatório")
    String nome
) {}
