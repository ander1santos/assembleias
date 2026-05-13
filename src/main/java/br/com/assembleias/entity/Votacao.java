package br.com.assembleias.entity;

import br.com.assembleias.converter.BooleanSimNaoConverter;
import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "votacao",
       uniqueConstraints = {
          @UniqueConstraint(
             name = "uk_votacao_sessao_associado",
             columnNames = {
               "id_sessao",
               "id_associado"
             }
          )
       }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Votacao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "id_sessao")
    private Sessao sessao;

    @ManyToOne
    @JoinColumn(name = "id_associado")
    private Associado associado;

    @Convert(converter = BooleanSimNaoConverter.class)
    @Column(name = "voto", nullable = false, length = 1)
    private Boolean voto;
}
