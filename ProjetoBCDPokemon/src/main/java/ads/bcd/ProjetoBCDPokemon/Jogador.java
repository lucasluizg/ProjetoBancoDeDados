package ads.bcd.ProjetoBCDPokemon;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "Jogador", schema = "pokemon_bcd")
public class Jogador {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idJogador", nullable = false)
    private Integer id;

    @Column(name = "nickname", length = 45)
    private String nickname;

    @Column(name = "dataCadastro")
    private LocalDate dataCadastro;

    @ColumnDefault("1")
    @Column(name = "nivelTreinador", nullable = false)
    private Integer nivelTreinador;

    @ColumnDefault("0")
    @Column(name = "vitorias", nullable = false)
    private Integer vitorias;

    @ColumnDefault("0")
    @Column(name = "derrotas", nullable = false)
    private Integer derrotas;


}