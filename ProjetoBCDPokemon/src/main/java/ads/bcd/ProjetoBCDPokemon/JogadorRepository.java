package ads.bcd.ProjetoBCDPokemon;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface JogadorRepository extends CrudRepository<Jogador, Integer> {

    List<Jogador> findByOrderByVitoriasDesc();

    @Query(value = "SELECT j.* FROM Jogador j " +
                   "JOIN Carta c ON c.idJogador = j.idJogador " +
                   "JOIN Especie e ON c.idEspecie = e.idEspecie " +
                   "GROUP BY j.idJogador " +
                   "ORDER BY SUM((e.ataqueBase + e.defesaBase + e.hpBase) * c.nivel) DESC LIMIT 1", 
           nativeQuery = true)
    List<Jogador> findJogadorComMaiorPoderTotal();

    @Query(value = "SELECT j.* FROM Jogador j " +
                   "JOIN Carta c ON c.idJogador = j.idJogador " +
                   "JOIN Especie e ON c.idEspecie = e.idEspecie " +
                   "GROUP BY j.idJogador " +
                   "HAVING COUNT(DISTINCT e.raridade) = (SELECT COUNT(DISTINCT raridade) FROM Especie)", 
           nativeQuery = true)
    List<Jogador> findJogadoresComTodasAsRaridades();
}