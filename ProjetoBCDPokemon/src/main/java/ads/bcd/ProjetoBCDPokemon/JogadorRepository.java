package ads.bcd.ProjetoBCDPokemon;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface JogadorRepository extends CrudRepository<Jogador, Integer> {

    List<Jogador> findByOrderByVitoriasDesc();

    // Correção: Ajustado os nomes das tabelas e colunas para o padrão de banco de dados (snake_case)
    @Query(value = "SELECT j.* FROM jogador j " +
            "JOIN carta c ON c.id_jogador = j.id_jogador " +
            "JOIN especie e ON c.id_especie = e.id_especie " +
            "GROUP BY j.id_jogador " +
            "ORDER BY SUM((e.ataque_base + e.defesa_base + e.hp_base) * c.nivel) DESC LIMIT 1",
            nativeQuery = true)
    List<Jogador> findJogadorComMaiorPoderTotal();

    // Correção alternativa: Se você preferir não arriscar os nomes das colunas,
    // mude o retorno para Object[] e altere o TesteComponent (como vimos antes)
}