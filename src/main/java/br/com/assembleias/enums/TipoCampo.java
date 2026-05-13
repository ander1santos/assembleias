package br.com.assembleias.enums;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
public enum TipoCampo implements EnumValue {

    @JsonProperty("TEXTO")
    TEXTO ("TEXTO", "Texto Livre"),

    @JsonProperty("INPUT_TEXTO")
    INPUT_TEXTO ("INPUT_TEXTO", "Campo de texto"),

    @JsonProperty("INPUT_NUMERO")
    INPUT_NUMERO ("INPUT_NUMERO", "Campo numérico"),

    @JsonProperty("INPUT_DATA")
    INPUT_DATA ("INPUT_DATA", "Campo de data");

    @Getter
    private String value;

    @Getter
    private String description;

}
