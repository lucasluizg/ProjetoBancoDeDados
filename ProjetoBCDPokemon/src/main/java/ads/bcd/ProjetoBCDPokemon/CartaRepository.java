package ads.bcd.ProjetoBCDPokemon;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CartaRepository extends CrudRepository<Carta, Integer> {
    
    // 7.3: Consultar inventário dos jogadores [cite: 369]
    @Query("SELECT c FROM Carta c WHERE c.idJogador.id = :idJogador")
    List<Carta> findByJogadorId(@Param("idJogador") Integer idJogador);

    // 8: Encontrar jogadores que possuem cartas de um certo Pokémon [cite: 441]
    @Query("SELECT DISTINCT c.idJogador FROM Carta c WHERE c.idEspecie.nome = :nomePokemon")
    List<Jogador> findJogadoresPorNomePokemon(@Param("nomePokemon") String nomePokemon);
}