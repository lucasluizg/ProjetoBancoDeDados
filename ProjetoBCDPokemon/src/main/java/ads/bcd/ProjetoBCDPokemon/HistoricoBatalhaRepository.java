package ads.bcd.ProjetoBCDPokemon;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HistoricoBatalhaRepository extends CrudRepository<HistoricoBatalha, Integer> {
}