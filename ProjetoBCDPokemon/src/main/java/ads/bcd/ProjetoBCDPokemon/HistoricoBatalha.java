package ads.bcd.ProjetoBCDPokemon;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "HistoricoBatalha", schema = "pokemon_bcd")
public class HistoricoBatalha {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idHistoricoBatalha", nullable = false)
    private Integer id;

    @Column(name = "dataHora")
    private LocalDate dataHora;

    @Column(name = "poder")
    private Integer poder;

    @Column(name = "resultado", length = 45)
    private String resultado;

    @Column(name = "resultadoEmpate")
    private Integer resultadoEmpate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idMandante")
    private Jogador idMandante;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idVisitante")
    private Jogador idVisitante;


}