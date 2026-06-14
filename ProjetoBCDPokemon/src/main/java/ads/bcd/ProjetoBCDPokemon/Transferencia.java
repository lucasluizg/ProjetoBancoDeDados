package ads.bcd.ProjetoBCDPokemon;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "Transferencia", schema = "pokemon_bcd")
public class Transferencia {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idTransferencia", nullable = false)
    private Integer id;

    @Column(name = "dataTransferencia")
    private LocalDate dataTransferencia;


}