package ads.bcd.ProjetoBCDPokemon;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "HistoricoBatalha")
@Getter
@Setter
public class HistoricoBatalha {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idHistoricoBatalha")
    private Integer id;

    private LocalDate dataHora;
    private Integer poder;
    private String resultado;
    private Integer resultadoEmpate;

    @ManyToOne
    @JoinColumn(name = "idMandante")
    private Jogador mandante;

    @ManyToOne
    @JoinColumn(name = "idVisitante")
    private Jogador visitante;

    @ManyToOne
    @JoinColumn(name = "idCartaMandante")
    private Carta cartaMandante;

    @ManyToOne
    @JoinColumn(name = "idCartaVisitante")
    private Carta cartaVisitante;
}