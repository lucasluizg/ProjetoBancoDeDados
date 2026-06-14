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

    //TODO [Reverse Engineering] generate columns from DB
}