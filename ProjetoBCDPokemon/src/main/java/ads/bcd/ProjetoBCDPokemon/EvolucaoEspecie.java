package ads.bcd.ProjetoBCDPokemon;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "EvolucaoEspecie", schema = "pokemon_bcd")
public class EvolucaoEspecie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idEvolucaoEspecie", nullable = false)
    private Integer id;

    //TODO [Reverse Engineering] generate columns from DB
}