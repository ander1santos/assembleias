package br.com.assembleias.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.List;

import br.com.assembleias.enums.TipoTela;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ResponseDTO {

    private TipoTela tipo;

    private String titulo;

    private List<ResponseItensDTO> itens;

    private ResponseBotaoDTO botaoOk;

    private ResponseBotaoDTO botaoCancelar;
}
