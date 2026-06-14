package ads.bcd.ProjetoBCDPokemon;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "Especie", schema = "pokemon_bcd")
public class Especie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idEspecie", nullable = false)
    private Integer id;

    @Column(name = "Nome", length = 45)
    private String nome;

    @Column(name = "ataqueBase")
    private Integer ataqueBase;

    @Column(name = "defesaBase")
    private Integer defesaBase;

    @Column(name = "hpBase")
    private Integer hpBase;

    @Column(name = "raridade", length = 45)
    private String raridade;

    @Column(name = "vitoriaEvolucao")
    private Integer vitoriaEvolucao;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "idGrupo", nullable = false)
    private Grupo idGrupo;


}