package ads.bcd.ProjetoBCDPokemon;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "Carta", schema = "pokemon_bcd")
public class Carta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idCarta", nullable = false)
    private Integer id;

    @Column(name = "nivel")
    private Integer nivel;

    @Column(name = "vitoriasAtuais")
    private Integer vitoriasAtuais;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "idEspecie", nullable = false)
    private Especie idEspecie;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "idJogador", nullable = false)
    private Jogador idJogador;


}