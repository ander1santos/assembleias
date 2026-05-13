package br.com.assembleias.enums;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
public enum TipoTela implements EnumValue {

    @JsonProperty("FORMULARIO")
    FORMULARIO ("FORMULARIO",  "Formulário"),

    @JsonProperty("SELECAO")
    SELECAO ("SELECAO", "Seleção");

    @Getter
    private String value;

    @Getter
    private String description;
}
