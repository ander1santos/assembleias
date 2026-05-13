package br.com.assembleias.v1.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.assembleias.service.AssociadoService;
import br.com.assembleias.dto.ResponseDTO;
import br.com.assembleias.dto.ResponseBotaoDTO;
import br.com.assembleias.dto.ResponseItensDTO;
import br.com.assembleias.enums.TipoCampo;
import br.com.assembleias.enums.TipoTela;
import br.com.assembleias.v1.dto.AssociadoDTO;
import br.com.assembleias.v1.mapper.AssociadoMapper;
import br.com.assembleias.web.domain.OnCreate;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.groups.Default;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/associado")
@RequiredArgsConstructor
@Tag(name = "Associado")
public class AssociadoController {

    private final AssociadoService service;

    private final AssociadoMapper mapper;
    
    @PostMapping
    @Operation(summary = "Incluir associado")    
    public ResponseEntity<ResponseDTO> incluir(@RequestBody @Validated({ OnCreate.class, Default.class }) AssociadoDTO dto) {
        AssociadoDTO associadoDTO = mapper.toDTO(service.incluir(mapper.toEntity(dto)));
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ResponseDTO.builder()
                        .tipo(TipoTela.FORMULARIO)
                        .titulo("Cadastro de Associado")
                        .itens(List.of(
                            ResponseItensDTO.builder()
                                .tipo(TipoCampo.TEXTO)
                                .texto("Cadastro do associado ID "
                                        .concat(associadoDTO.id().toString())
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
