package br.com.assembleias.service;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import br.com.assembleias.entity.Pauta;
import br.com.assembleias.entity.Sessao;
import br.com.assembleias.exception.BusinessException;
import br.com.assembleias.repository.SessaoRepository;
import br.com.assembleias.v1.dto.SessaoDTO;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SessaoService {

    private final SessaoRepository repository;

    private final PautaService pautaService;

    public Sessao buscar(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Sessao incluir(SessaoDTO dto) {
        try {
            Pauta pauta = pautaService.buscar(dto.idPauta());
            if (pauta == null) {
                throw new BusinessException("Pauta informada não encontrada.");
            }

            LocalDateTime inicio = LocalDateTime.now();

            Sessao sessao = Sessao.builder()
                                .pauta(pauta)
                                .dataHoraInicio(inicio)
                                .dataHoraFim(inicio.plusMinutes(
                                    dto.duracaoMinutos() != null && dto.duracaoMinutos() > 0 
                                        ? dto.duracaoMinutos() : 1
                                ))
                                .build();

            Sessao sessaoSalva = repository.save(sessao);

            pautaService.alterar(
                pauta.withIdSessaoVigente(sessaoSalva.getId())
                     .withNumeroVotosSim(0)
                     .withNumeroVotosNao(0)
            );

            return sessaoSalva;

        } catch (BusinessException e) {
            throw e;
        } catch (Exception e) {
            e.printStackTrace();
            throw new BusinessException("Erro inesperado ao salvar sessão.");
        }
    }    
}
