package br.com.assembleias.v1.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.assembleias.dto.ResponseDTO;
import br.com.assembleias.dto.ResponseBotaoDTO;
import br.com.assembleias.dto.ResponseItensDTO;
import br.com.assembleias.enums.TipoCampo;
import br.com.assembleias.enums.TipoTela;
import br.com.assembleias.service.PautaService;
import br.com.assembleias.v1.dto.PautaDTO;
import br.com.assembleias.v1.dto.PautaResponseDTO;
import br.com.assembleias.v1.mapper.PautaMapper;
import br.com.assembleias.web.domain.OnCreate;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.groups.Default;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/pauta")
@RequiredArgsConstructor
@Tag(name = "Pauta")
public class PautaController {

    private final PautaService service;

    private final PautaMapper mapper;

    @GetMapping("/{id}")
    @Operation(summary = "Buscar pauta")
    public ResponseEntity<ResponseDTO> buscar(@PathVariable Long id) {
        PautaResponseDTO response = mapper.toResponseDTO(service.buscar(id));
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ResponseDTO.builder()
                        .tipo(TipoTela.FORMULARIO)
                        .titulo("Resultado de Pauta")
                        .itens(List.of(
                            ResponseItensDTO.builder()
                                .tipo(TipoCampo.TEXTO)
                                .texto("Assunto: ".concat(response.assunto()))
                                .build(),
                            ResponseItensDTO.builder()
                                .tipo(TipoCampo.TEXTO)
                                .texto("Votos Sim: ".concat(response.numeroVotosSim() != null ? response.numeroVotosSim().toString() : "0"))
                                .build(),
                            ResponseItensDTO.builder()
                                .tipo(TipoCampo.TEXTO)
                                .texto("Votos Não: ".concat(response.numeroVotosNao() != null ? response.numeroVotosNao().toString() : "0"))
                                .build()
                        ))
                        .botaoOk(ResponseBotaoDTO.builder()
                            .texto("Principal")
                            .url("http://localhost:8080/tela/principal")
                            .build())
                        .build()
                );
    }

    @PostMapping
    @Operation(summary = "Incluir pauta")    
    public ResponseEntity<ResponseDTO> incluir(@RequestBody @Validated({ OnCreate.class, Default.class }) PautaDTO dto) {
        PautaDTO pautaDTO = mapper.toDTO(service.incluir(mapper.toEntity(dto)));
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ResponseDTO.builder()
                        .tipo(TipoTela.FORMULARIO)
                        .titulo("Cadastro de Pauta")
                        .itens(List.of(
                            ResponseItensDTO.builder()
                                .tipo(TipoCampo.TEXTO)
                                .texto("Cadastro da Pauta com ID "
                                        .concat(pautaDTO.id().toString())
                                        .concat(" realizado com sucesso!"))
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
