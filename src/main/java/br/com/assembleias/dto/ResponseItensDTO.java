package br.com.assembleias.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

import br.com.assembleias.enums.TipoCampo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ResponseItensDTO {

    private TipoCampo tipo;

    private String texto;

    private String id;

    private String titulo;

    private Object valor;

    private String url;

    private Object body;
}
