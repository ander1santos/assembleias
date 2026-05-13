package br.com.assembleias.service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.springframework.stereotype.Service;

import br.com.assembleias.entity.Associado;
import br.com.assembleias.entity.Pauta;
import br.com.assembleias.entity.Sessao;
import br.com.assembleias.entity.Votacao;
import br.com.assembleias.exception.BusinessException;
import br.com.assembleias.repository.VotacaoRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class VotacaoService {

    private final VotacaoRepository repository;

    private final AssociadoService associadoService;

    private final SessaoService sessaoService;

    private final PautaService pautaService;

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    public Votacao incluir(Votacao entity) {
        try {
            Associado associado = associadoService.buscar(entity.getAssociado().getId());
            if (associado == null) {
                throw new BusinessException("Associado informado não encontrado.");
            }

            Sessao sessao = validarSessao(entity.getSessao().getId());

            boolean votacaoExistente = repository.existsBySessaoIdAndAssociadoId(sessao.getId(), associado.getId());
            if (votacaoExistente) {
                throw new BusinessException("Votação já realizada para este associado e sessão.");
            }

            Pauta pauta = validarPauta(sessao.getPauta(), sessao.getId());

            atualizarPauta(pauta, entity.getVoto());

            return repository.save(entity);

        } catch (BusinessException e) {
            throw e;
        } catch (Exception e) {
            e.printStackTrace();
            throw new BusinessException("Erro inesperado ao salvar a votação");
        }
    }

    private Sessao validarSessao(Long id) {
        Sessao sessao = sessaoService.buscar(id);
        if (sessao == null) {
            throw new BusinessException("Sessão informada não encontrada.");
        }

        if (sessao.getDataHoraFim() != null && !sessao.getDataHoraFim().isAfter(LocalDateTime.now())) {
            String datahoraFimFormatada = sessao.getDataHoraFim().format(FORMATTER);
            throw new BusinessException("Sessão de votação foi encerrada em ".concat(datahoraFimFormatada));
        }

        return sessao;
    }

    private Pauta validarPauta(Pauta pauta, Long idSessao) {
        if (pauta == null) {
            throw new BusinessException("Pauta associada à sessão não encontrada.");
        }

        if (pauta.getIdSessaoVigente() == null || !pauta.getIdSessaoVigente().equals(idSessao)) {
            throw new BusinessException("Sessão informada não está mais vigente na pauta '".concat(pauta.getAssunto()).concat("'."));
        }

        return pauta;
    }

    private void atualizarPauta(Pauta pauta, Boolean voto) {
        if (Boolean.TRUE.equals(voto)) {
            pauta.setNumeroVotosSim(pauta.getNumeroVotosSim() != null ? pauta.getNumeroVotosSim() + 1 : 1);
        } else {
            pauta.setNumeroVotosNao(pauta.getNumeroVotosNao() != null ? pauta.getNumeroVotosNao() + 1 : 1);
        }

        pautaService.alterar(pauta);
    }
}
