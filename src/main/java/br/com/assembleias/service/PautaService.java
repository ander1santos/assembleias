package br.com.assembleias.service;

import org.springframework.stereotype.Service;

import br.com.assembleias.entity.Pauta;
import br.com.assembleias.exception.BusinessException;
import br.com.assembleias.repository.PautaRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PautaService {

    private final PautaRepository repository;

    public Pauta buscar(Long id) {
        return repository.findById(id).orElse(null);
    }
    
    public Pauta incluir(Pauta pauta) {
        try {
            return repository.save(pauta);

        } catch (Exception e) {
            e.printStackTrace();
            throw new BusinessException("Erro inesperado ao incluir pauta.");
        }
    }

    public Pauta alterar(Pauta pauta) {
        try {
            if (pauta.getId() == null) {
                throw new BusinessException("ID da pauta é obrigatório para alteração.");
            }

             Pauta pautaExistente = buscar(pauta.getId());
            if (pautaExistente == null) {
                throw new BusinessException("Pauta informada não encontrada.");
            }

            return repository.save(pauta);

        } catch (Exception e) {
            e.printStackTrace();
            throw new BusinessException("Erro inesperado ao alterar pauta.");
        }
    }

    
}
