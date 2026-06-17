package ads.bcd.ProjetoBCDPokemon;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface TransferenciaRepository extends CrudRepository<Transferencia, Integer> {

  
    @Query(value = "SELECT e.Nome, COUNT(t.idTransferencia) as total FROM Transferencia t " +
                   "JOIN Carta c ON t.idCarta = c.idCarta " +
                   "JOIN Especie e ON c.idEspecie = e.idEspecie " +
                   "WHERE LOWER(e.raridade) = 'alta' " +
                   "GROUP BY e.idEspecie " +
                   "ORDER BY total DESC", nativeQuery = true)
    List<Object[]> findCartasLendariasMaisTransferidas();
}