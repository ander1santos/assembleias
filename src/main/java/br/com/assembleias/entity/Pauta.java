package br.com.assembleias.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.With;

@Entity
@Table(name = "pauta")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@With
public class Pauta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "assunto", nullable = false)
    private String assunto;

    @Column(name = "numero_votos_sim")
    private Integer numeroVotosSim;

    @Column(name = "numero_votos_nao")
    private Integer numeroVotosNao;

    @Column(name = "id_sessao_vigente")
    private Long idSessaoVigente;
}
