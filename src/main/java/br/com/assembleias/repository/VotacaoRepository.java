package br.com.assembleias.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.com.assembleias.entity.Votacao;

@Repository
public interface VotacaoRepository extends JpaRepository<Votacao, Long> {

    boolean existsBySessaoIdAndAssociadoId(Long idSessao, Long idAssociado);

}
