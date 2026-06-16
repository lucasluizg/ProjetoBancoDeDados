package ads.bcd.ProjetoBCDPokemon;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "EvolucaoCarta", schema = "pokemon_bcd")
public class EvolucaoCarta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idEvolucaoCarta", nullable = false)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idEspecieAtual")
    private Especie idEspecieAtual;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idEspecieProxima")
    private Especie idEspecieProxima;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "idCarta", nullable = false)
    private Carta idCarta;


}