package br.com.assembleias.v1.dto;

public record PautaResponseDTO(
    Long id,
    String assunto,
    Integer numeroVotosSim,
    Integer numeroVotosNao,
    Long idSessaoVigente
) { }
