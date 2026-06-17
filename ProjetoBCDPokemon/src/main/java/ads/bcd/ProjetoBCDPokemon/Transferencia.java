package ads.bcd.ProjetoBCDPokemon;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "Transferencia", schema = "pokemon_bcd")
@Getter
@Setter
public class Transferencia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idTransferencia")
    private Integer id;

    @Column(name = "dataTransferencia")
    private LocalDate dataTransferencia;

    @ManyToOne
    @JoinColumn(name = "idJogadorAtual")
    private Jogador jogadorAtual;

    @ManyToOne
    @JoinColumn(name = "idJogadorProximo")
    private Jogador jogadorProximo;

    @ManyToOne
    @JoinColumn(name = "idCarta", nullable = false)
    private Carta carta;
}