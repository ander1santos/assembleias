package br.com.assembleias.service;

import org.springframework.stereotype.Service;

import br.com.assembleias.client.ValidadorCPFClient;
import br.com.assembleias.entity.Associado;
import br.com.assembleias.exception.BusinessException;
import br.com.assembleias.repository.AssociadoRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AssociadoService {

    private final AssociadoRepository repository;

    private final ValidadorCPFClient validadorCPFClient;

    public Associado buscar(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Associado incluir(Associado associado) {
        try {
            if (associado.getId() != null) {
                throw new BusinessException("Não informar id para inclusão de Associoado.");
            }
            
            Associado associadoExistente = repository.findByCpf(associado.getCpf()).orElse(null);
            if (associadoExistente != null) {
                throw new BusinessException("Associado com CPF já cadastrado.");
            }            

            // Validação do CPF utilizando o serviço externo - Não disponível no momento.
            //Object resposta = validadorCPFClient.validar(associado.getCpf());
            //if (resposta == null || resposta.toString().contains("UNABLE_TO_VOTE")) {
            //    throw new BusinessException("CPF inválido ou não autorizado a votar.");
            //}
            
            return repository.save(associado);

        } catch (BusinessException e) {
            throw e;
        } catch (Exception e) {
            e.printStackTrace();
            throw new BusinessException("Erro inesperado ao salvar associado.");
        }
    }
}
