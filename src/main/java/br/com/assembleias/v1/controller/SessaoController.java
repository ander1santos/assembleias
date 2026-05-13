package br.com.assembleias.v1.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import br.com.assembleias.dto.ResponseDTO;
import br.com.assembleias.dto.ResponseBotaoDTO;
import br.com.assembleias.dto.ResponseItensDTO;
import br.com.assembleias.enums.TipoCampo;
import br.com.assembleias.enums.TipoTela;
import br.com.assembleias.service.SessaoService;
import br.com.assembleias.v1.dto.SessaoDTO;
import br.com.assembleias.v1.mapper.SessaoMapper;
import br.com.assembleias.web.domain.OnCreate;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.groups.Default;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/sessao")
@RequiredArgsConstructor
@Tag(name = "Sessão")
public class SessaoController {

    private final SessaoService service;

    private final SessaoMapper mapper;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Incluir sessão")
    public ResponseEntity<ResponseDTO> incluir(@RequestBody @Validated({ OnCreate.class, Default.class }) SessaoDTO dto) {
        SessaoDTO sessaoDTO = mapper.toDTO(service.incluir(dto));
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ResponseDTO.builder()
                        .tipo(TipoTela.FORMULARIO)
                        .titulo("Cadastro de Sessão")
                        .itens(List.of(
                            ResponseItensDTO.builder()
                                .tipo(TipoCampo.TEXTO)
                                .texto("Cadastro da Sessão com ID "
                                        .concat(sessaoDTO.id().toString())
                                        .concat(" com duração de ")
                                        .concat(dto.duracaoMinutos() != null && dto.duracaoMinutos() > 0 
                                            ? dto.duracaoMinutos().toString() : "1")
                                        .concat(" minuto(s) realizado com sucesso!"))
                                .build()
                        ))
                        .botaoOk(ResponseBotaoDTO.builder()
                            .texto("Principal")
                            .url("http://localhost:8080/tela/principal")
                            .build())
                        .build()
                );
    }
}
