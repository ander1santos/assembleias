package br.com.assembleias.v1.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import br.com.assembleias.dto.ResponseDTO;
import br.com.assembleias.dto.ResponseBotaoDTO;
import br.com.assembleias.dto.ResponseItensDTO;
import br.com.assembleias.enums.TipoCampo;
import br.com.assembleias.enums.TipoTela;
import br.com.assembleias.v1.dto.AssociadoDTO;
import br.com.assembleias.v1.dto.PautaDTO;
import br.com.assembleias.v1.dto.SessaoDTO;
import br.com.assembleias.v1.dto.VotacaoDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/tela")
@RequiredArgsConstructor
@Tag(name = "Tela")
public class TelaController {

    @GetMapping("/principal")
    @Operation(summary = "Tela Principal")
    public ResponseEntity<ResponseDTO> principal() {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(
                    ResponseDTO.builder()
                        .tipo(TipoTela.SELECAO)
                        .titulo("Tela Principal")
                        .itens(List.of(
                            ResponseItensDTO.builder()
                                .texto("Cadastrar Associados")
                                .url("http://localhost:8080/tela/associado")
                                .build(),
                            ResponseItensDTO.builder()
                                .texto("Cadastrar Pautas")
                                .url("http://localhost:8080/tela/pauta")
                                .build(),                            
                            ResponseItensDTO.builder()
                                .texto("Cadastrar Sessão")
                                .url("http://localhost:8080/tela/sessao")
                                .build(),
                            ResponseItensDTO.builder()
                                .texto("Votar")
                                .url("http://localhost:8080/tela/votacao")
                                .build()
                        ))
                        .build()
                );
    }

    @GetMapping("/associado")
    @Operation(summary = "Cadastro Associado")
    public ResponseEntity<ResponseDTO> associado() {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(
                    ResponseDTO.builder()
                        .tipo(TipoTela.FORMULARIO)
                        .titulo("Cadastro de Associados")
                        .itens(List.of(
                            ResponseItensDTO.builder()
                                .tipo(TipoCampo.INPUT_NUMERO)
                                .id("cpf")
                                .titulo("CPF")
                                .valor(null)
                                .build(),
                            ResponseItensDTO.builder()
                                .tipo(TipoCampo.INPUT_TEXTO)
                                .id("nome")
                                .titulo("Nome")
                                .valor(String.valueOf(""))
                                .build()
                        ))
                        .botaoOk(ResponseBotaoDTO.builder()
                            .texto("Salvar")
                            .url("http://localhost:8080/api/v1/associado")
                            .body(new AssociadoDTO(null, null, ""))
                            .build())
                        .botaoCancelar(ResponseBotaoDTO.builder()
                            .texto("Cancelar")
                            .url("http://localhost:8080/tela/principal")
                            .build())
                        .build()
                );
    }

    @GetMapping("/pauta")
    @Operation(summary = "Cadastro Pauta")
    public ResponseEntity<ResponseDTO> pauta() {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(
                    ResponseDTO.builder()
                        .tipo(TipoTela.FORMULARIO)
                        .titulo("Cadastro de Pautas")
                        .itens(List.of(
                            ResponseItensDTO.builder()
                                .tipo(TipoCampo.INPUT_TEXTO)
                                .id("assunto")
                                .titulo("Assunto")
                                .valor(String.valueOf(""))
                                .build()
                        ))
                        .botaoOk(ResponseBotaoDTO.builder()
                            .texto("Salvar")
                            .url("http://localhost:8080/api/v1/pauta")
                            .body(new PautaDTO(null, ""))
                            .build())
                        .botaoCancelar(ResponseBotaoDTO.builder()
                            .texto("Cancelar")
                            .url("http://localhost:8080/tela/principal")
                            .build())
                        .build()
                );
    }

    @GetMapping("/sessao")
    @Operation(summary = "Cadastro Sessão")
    public ResponseEntity<ResponseDTO> sessao() {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(
                    ResponseDTO.builder()
                        .tipo(TipoTela.FORMULARIO)
                        .titulo("Cadastro de Sessão")
                        .itens(List.of(
                            ResponseItensDTO.builder()
                                .tipo(TipoCampo.INPUT_NUMERO)
                                .id("idPauta")
                                .titulo("ID da Pauta")
                                .valor(null)
                                .build(),
                            ResponseItensDTO.builder()
                                .tipo(TipoCampo.INPUT_NUMERO)
                                .id("duracaoMinutos")
                                .titulo("Duração (minutos)")
                                .valor(null)
                                .build()
                        ))
                        .botaoOk(ResponseBotaoDTO.builder()
                            .texto("Salvar")
                            .url("http://localhost:8080/api/v1/sessao")
                            .body(new SessaoDTO(null, null, null))
                            .build())
                        .botaoCancelar(ResponseBotaoDTO.builder()
                            .texto("Cancelar")
                            .url("http://localhost:8080/tela/principal")
                            .build())
                        .build()
                );
    }

    @GetMapping("/votacao")
    @Operation(summary = "Cadastro Votação")
    public ResponseEntity<ResponseDTO> votacao() {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(
                    ResponseDTO.builder()
                        .tipo(TipoTela.FORMULARIO)
                        .titulo("Cadastro de Votação")
                        .itens(List.of(
                            ResponseItensDTO.builder()
                                .tipo(TipoCampo.INPUT_NUMERO)
                                .id("idSessao")
                                .titulo("ID da Sessão")
                                .valor(null)
                                .build(),
                            ResponseItensDTO.builder()
                                .tipo(TipoCampo.INPUT_NUMERO)
                                .id("idAssociado")
                                .titulo("ID do Associado")
                                .valor(null)
                                .build(),
                            ResponseItensDTO.builder()
                                .tipo(TipoCampo.INPUT_TEXTO)
                                .id("voto")
                                .titulo("Voto")
                                .valor(String.valueOf(""))
                                .build()
                        ))
                        .botaoOk(ResponseBotaoDTO.builder()
                            .texto("Salvar")
                            .url("http://localhost:8080/api/v1/votacao")
                            .body(new VotacaoDTO(null, null, null, false))
                            .build())
                        .botaoCancelar(ResponseBotaoDTO.builder()
                            .texto("Cancelar")
                            .url("http://localhost:8080/tela/principal")
                            .build())
                        .build()
                );
    }
    
}
