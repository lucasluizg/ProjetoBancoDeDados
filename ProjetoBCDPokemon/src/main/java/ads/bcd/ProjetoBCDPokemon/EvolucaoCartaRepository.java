package ads.bcd.ProjetoBCDPokemon;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface EvolucaoCartaRepository extends CrudRepository<EvolucaoCarta, Integer> {

    // 7.7: Mostrar quantidade de evoluções por jogador [cite: 404]
    @Query(value = "SELECT j.nickname, COUNT(ec.idEvolucaoCarta) FROM EvolucaoCarta ec " +
                   "JOIN Carta c ON ec.idCarta = c.idCarta " +
                   "JOIN Jogador j ON c.idJogador = j.idJogador " +
                   "GROUP BY j.idJogador", nativeQuery = true)
    List<Object[]> findQuantidadeDeEvolucoesPorJogador();

    // 8: Quantidade de evoluções realizadas por carta física [cite: 439]
    @Query(value = "SELECT ec.idCarta, COUNT(ec.idEvolucaoCarta) FROM EvolucaoCarta ec " +
                   "GROUP BY ec.idCarta", nativeQuery = true)
    List<Object[]> findQuantidadeDeEvolucoesPorCarta();
}