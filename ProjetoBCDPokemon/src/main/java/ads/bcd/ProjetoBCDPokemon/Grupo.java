package ads.bcd.ProjetoBCDPokemon;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.lang.NonNull;

@Entity // Diz ao JPA que esta classe é uma tabela
@Data // Gera Getters, Setters, ToString, etc.
@NoArgsConstructor // Construtor padrão (OBRIGATÓRIO para o JPA)
@AllArgsConstructor

public class Grupo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idGrupo;

    private String Nome;

}
