package br.com.assembleias.exception;

import java.util.List;

import br.com.assembleias.dto.ResponseDTO;
import br.com.assembleias.dto.ResponseBotaoDTO;
import br.com.assembleias.dto.ResponseItensDTO;
import br.com.assembleias.enums.TipoCampo;
import br.com.assembleias.enums.TipoTela;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<?> handleBusinessException(BusinessException ex) {
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(ResponseDTO.builder()
                        .tipo(TipoTela.FORMULARIO)
                        .titulo("ERRO")
                        .itens(List.of(
                            ResponseItensDTO.builder()
                                .tipo(TipoCampo.TEXTO)
                                .texto(ex.getMessage())
                                .build()
                        ))
                        .botaoOk(ResponseBotaoDTO.builder()
                            .texto("Principal")
                            .url("http://localhost:8080/tela/principal")
                            .build())
                        .botaoCancelar(ResponseBotaoDTO.builder()
                            .texto("Voltar")
                            .url("javascript:history.back()")
                            .build())
                        .build()
                );
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<?> handleValidation(MethodArgumentNotValidException ex) {

        StringBuilder erros = new StringBuilder();

        ex.getBindingResult()
                .getFieldErrors()
                .forEach(error ->
                    erros.append(error.getDefaultMessage()).append("; ")
                );

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(ResponseDTO.builder()
                        .tipo(TipoTela.FORMULARIO)
                        .titulo("ERRO")
                        .itens(List.of(
                            ResponseItensDTO.builder()
                                .tipo(TipoCampo.TEXTO)
                                .texto(erros.toString())
                                .build()
                        ))
                        .botaoOk(ResponseBotaoDTO.builder()
                            .texto("Principal")
                            .url("http://localhost:8080/tela/principal")
                            .build())
                        .botaoCancelar(ResponseBotaoDTO.builder()
                            .texto("Voltar")
                            .url("javascript:history.back()")
                            .build())
                        .build()
                );
    }
}
