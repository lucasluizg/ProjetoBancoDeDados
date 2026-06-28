package ads.bcd.ProjetoBCDPokemon;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface JogadorRepository extends CrudRepository<Jogador, Integer> {

    Optional<Jogador> findByNicknameIgnoreCase(String nickname);

    List<Jogador> findByOrderByVitoriasDesc();

    // Correção: Ajustado os nomes das tabelas e colunas para o padrão de banco de dados (snake_case)

    @Query(value = "SELECT j.* FROM Jogador j " +
            "JOIN Carta c ON c.idJogador = j.idJogador " +
            "JOIN Especie e ON e.idEspecie = c.idEspecie " +
            "GROUP BY j.idJogador " +
            "ORDER BY SUM(e.ataqueBase + e.defesaBase + e.hpBase) DESC " +
            "LIMIT 1", nativeQuery = true)
    List<Jogador> findJogadorComMaiorPoderTotal();

    // Correção alternativa: Se você preferir não arriscar os nomes das colunas,
    // mude o retorno para Object[] e altere o TesteComponent (como vimos antes)

    @Query(value = "SELECT j.nickname FROM Jogador j " +
                   "JOIN Carta c ON c.idJogador = j.idJogador " +
                   "JOIN Especie e ON e.idEspecie = c.idEspecie " +
                   "GROUP BY j.idJogador " +
                   "HAVING COUNT(DISTINCT LOWER(e.raridade)) >= 3", nativeQuery = true)
    List<String> findJogadoresComTodasRaridades();
}